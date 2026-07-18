import { HttpInterceptorFn } from '@angular/common/http';
import { inject } from '@angular/core';
import { MsalService } from '@azure/msal-angular';
import { catchError, of, switchMap } from 'rxjs';
import { environment } from '../../environments/environment';

/**
 * Adjunta el ID token (no el access token) como Authorization: Bearer a las
 * llamadas hacia nuestro propio backend (API Gateway -> BFF).
 *
 * No usamos el access token de Microsoft Graph porque Microsoft no garantiza que
 * un tercero pueda validar su firma (esta pensado para que solo Graph lo valide),
 * lo que causaba "Invalid signature" en el BFF. El ID token si esta firmado con
 * las claves publicas estandar del tenant y es la opcion correcta mientras no
 * exista un App Registration propio con un scope de API expuesto (ver README).
 */
export const idTokenInterceptor: HttpInterceptorFn = (req, next) => {
  if (!req.url.startsWith(environment.apiBaseUrl)) {
    return next(req);
  }

  const msalService = inject(MsalService);
  const account = msalService.instance.getActiveAccount();
  if (!account) {
    return next(req);
  }

  return msalService.acquireTokenSilent({ scopes: environment.apiConfig.scopes, account }).pipe(
    switchMap((result) => {
      const authReq = req.clone({
        headers: req.headers.set('Authorization', `Bearer ${result.idToken}`),
      });
      return next(authReq);
    }),
    catchError(() => next(req))
  );
};
