import { Component } from '@angular/core';

@Component({
  selector: 'login-failed',
  standalone: true,
  template: `
    <div class="login-screen">
      <div class="login-card">
        <p>El inicio de sesión falló. Por favor intenta nuevamente.</p>
        <a href="/">Volver al inicio</a>
      </div>
    </div>
  `,
})
export class FailedComponent {}
