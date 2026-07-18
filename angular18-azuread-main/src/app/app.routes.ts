import { Routes } from '@angular/router';
import { MsalGuard } from '@azure/msal-angular';
import { FailedComponent } from './failed/failed.component';
import { HomeComponent } from './home/home.component';
import { ShellComponent } from './layout/shell/shell.component';
import { DashboardComponent } from './features/dashboard/dashboard.component';
import { PacientesListaComponent } from './features/pacientes/lista/pacientes-lista.component';
import { PacienteDetalleComponent } from './features/pacientes/detalle/paciente-detalle.component';
import { AlertasListaComponent } from './features/alertas/alertas-lista.component';
import { SimulacionComponent } from './features/simulacion/simulacion.component';
import { ConfiguracionComponent } from './features/configuracion/configuracion.component';

export const routes: Routes = [
  {
    path: '',
    component: HomeComponent,
  },
  {
    path: 'login-failed',
    component: FailedComponent,
  },
  {
    path: 'app',
    component: ShellComponent,
    canActivate: [MsalGuard],
    children: [
      { path: '', redirectTo: 'dashboard', pathMatch: 'full' },
      { path: 'dashboard', component: DashboardComponent },
      { path: 'pacientes', component: PacientesListaComponent },
      { path: 'pacientes/:id', component: PacienteDetalleComponent },
      { path: 'alertas', component: AlertasListaComponent },
      { path: 'simulacion', component: SimulacionComponent },
      { path: 'configuracion', component: ConfiguracionComponent },
    ],
  },
];
