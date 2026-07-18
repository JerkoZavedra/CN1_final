import { CommonModule } from '@angular/common';
import { Component, Inject, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { MatButtonModule } from '@angular/material/button';
import { MatIconModule } from '@angular/material/icon';
import {
  MSAL_GUARD_CONFIG,
  MsalBroadcastService,
  MsalGuardConfiguration,
  MsalService,
} from '@azure/msal-angular';
import {
  AuthenticationResult,
  EventMessage,
  EventType,
  InteractionStatus,
  PopupRequest,
  RedirectRequest,
} from '@azure/msal-browser';
import { filter } from 'rxjs/operators';

@Component({
  selector: 'app-home',
  templateUrl: './home.component.html',
  styleUrl: './home.component.scss',
  standalone: true,
  imports: [CommonModule, MatButtonModule, MatIconModule],
})
export class HomeComponent implements OnInit {
  loginDisplay = false;

  constructor(
    @Inject(MSAL_GUARD_CONFIG) private msalGuardConfig: MsalGuardConfiguration,
    private authService: MsalService,
    private msalBroadcastService: MsalBroadcastService,
    private router: Router
  ) {}

  ngOnInit(): void {
    this.msalBroadcastService.msalSubject$
      .pipe(filter((msg: EventMessage) => msg.eventType === EventType.LOGIN_SUCCESS))
      .subscribe((result: EventMessage) => {
        const payload = result.payload as AuthenticationResult;
        this.authService.instance.setActiveAccount(payload.account);
      });

    this.msalBroadcastService.inProgress$
      .pipe(filter((status: InteractionStatus) => status === InteractionStatus.None))
      .subscribe(() => this.setLoginDisplay());
  }

  setLoginDisplay(): void {
    this.loginDisplay = this.authService.instance.getAllAccounts().length > 0;
  }

  loginPopup(): void {
    const request = this.msalGuardConfig.authRequest
      ? ({ ...this.msalGuardConfig.authRequest } as PopupRequest)
      : undefined;

    this.authService.loginPopup(request).subscribe((response: AuthenticationResult) => {
      this.authService.instance.setActiveAccount(response.account);
      this.setLoginDisplay();
      this.router.navigateByUrl('/app/dashboard');
    });
  }

  loginRedirect(): void {
    const request = this.msalGuardConfig.authRequest
      ? ({ ...this.msalGuardConfig.authRequest } as RedirectRequest)
      : undefined;
    this.authService.loginRedirect(request);
  }

  irAlDashboard(): void {
    this.router.navigateByUrl('/app/dashboard');
  }
}
