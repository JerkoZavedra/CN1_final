import { CommonModule } from '@angular/common';
import { Component, OnDestroy, OnInit } from '@angular/core';
import { MatProgressSpinnerModule } from '@angular/material/progress-spinner';
import { Subject, catchError, interval, of, startWith, switchMap, takeUntil } from 'rxjs';
import { Dashboard } from '../../core/models/dashboard.model';
import { DashboardService } from '../../core/services/dashboard.service';
import { StatCardComponent } from '../../shared/stat-card/stat-card.component';

const INTERVALO_REFRESCO_MS = 5000;

@Component({
  selector: 'app-dashboard',
  standalone: true,
  imports: [CommonModule, StatCardComponent, MatProgressSpinnerModule],
  templateUrl: './dashboard.component.html',
  styleUrl: './dashboard.component.scss',
})
export class DashboardComponent implements OnInit, OnDestroy {
  datos: Dashboard | null = null;
  cargando = true;
  error = false;

  private readonly destroying$ = new Subject<void>();

  constructor(private dashboardService: DashboardService) {}

  ngOnInit(): void {
    // Refresca solo automaticamente cada 5s para que el dashboard refleje en vivo
    // lo que va llegando via Kafka/RabbitMQ, sin que haya que navegar fuera y volver.
    interval(INTERVALO_REFRESCO_MS)
      .pipe(
        startWith(0),
        switchMap(() =>
          this.dashboardService.resumen().pipe(
            catchError(() => {
              this.error = true;
              return of(null);
            })
          )
        ),
        takeUntil(this.destroying$)
      )
      .subscribe((datos) => {
        this.cargando = false;
        if (datos) {
          this.datos = datos;
          this.error = false;
        }
      });
  }

  ngOnDestroy(): void {
    this.destroying$.next();
    this.destroying$.complete();
  }
}
