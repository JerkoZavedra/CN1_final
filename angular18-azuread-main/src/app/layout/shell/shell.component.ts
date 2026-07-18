import { CommonModule } from '@angular/common';
import { Component } from '@angular/core';
import { RouterLink, RouterLinkActive, RouterOutlet } from '@angular/router';
import { MatIconModule } from '@angular/material/icon';
import { MatListModule } from '@angular/material/list';
import { MatSidenavModule } from '@angular/material/sidenav';
import { MatToolbarModule } from '@angular/material/toolbar';
import { MatButtonModule } from '@angular/material/button';
import { MatMenuModule } from '@angular/material/menu';
import { MsalService } from '@azure/msal-angular';

interface ItemMenu {
  ruta: string;
  etiqueta: string;
  icono: string;
}

@Component({
  selector: 'app-shell',
  standalone: true,
  imports: [
    CommonModule,
    RouterOutlet,
    RouterLink,
    RouterLinkActive,
    MatIconModule,
    MatListModule,
    MatSidenavModule,
    MatToolbarModule,
    MatButtonModule,
    MatMenuModule,
  ],
  templateUrl: './shell.component.html',
  styleUrl: './shell.component.scss',
})
export class ShellComponent {
  menu: ItemMenu[] = [
    { ruta: 'dashboard', etiqueta: 'Dashboard', icono: 'space_dashboard' },
    { ruta: 'pacientes', etiqueta: 'Pacientes', icono: 'personal_injury' },
    { ruta: 'alertas', etiqueta: 'Alertas', icono: 'notification_important' },
    { ruta: 'simulacion', etiqueta: 'Simulación', icono: 'monitor_heart' },
    { ruta: 'configuracion', etiqueta: 'Configuración', icono: 'settings' },
  ];

  constructor(private authService: MsalService) {}

  get nombreUsuario(): string {
    const cuenta = this.authService.instance.getActiveAccount();
    return cuenta?.name ?? cuenta?.username ?? 'Usuario';
  }

  cerrarSesion(): void {
    this.authService.logoutRedirect({ postLogoutRedirectUri: '/' });
  }
}
