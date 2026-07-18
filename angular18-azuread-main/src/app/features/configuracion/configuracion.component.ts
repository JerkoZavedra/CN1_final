import { CommonModule } from '@angular/common';
import { Component } from '@angular/core';
import { MatButtonModule } from '@angular/material/button';
import { MatIconModule } from '@angular/material/icon';
import { MsalService } from '@azure/msal-angular';
import { environment } from '../../../environments/environment';

@Component({
  selector: 'app-configuracion',
  standalone: true,
  imports: [CommonModule, MatButtonModule, MatIconModule],
  templateUrl: './configuracion.component.html',
  styleUrl: './configuracion.component.scss',
})
export class ConfiguracionComponent {
  apiBaseUrl = environment.apiBaseUrl;
  entorno = environment.production ? 'Producción' : 'Desarrollo';

  constructor(private authService: MsalService) {}

  get cuenta() {
    return this.authService.instance.getActiveAccount();
  }

  cerrarSesion(): void {
    this.authService.logoutRedirect({ postLogoutRedirectUri: '/' });
  }
}
