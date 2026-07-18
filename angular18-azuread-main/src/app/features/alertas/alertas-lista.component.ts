import { CommonModule } from '@angular/common';
import { Component, OnDestroy, OnInit } from '@angular/core';
import { MatButtonModule } from '@angular/material/button';
import { MatIconModule } from '@angular/material/icon';
import { MatProgressSpinnerModule } from '@angular/material/progress-spinner';
import { MatSnackBar } from '@angular/material/snack-bar';
import { MatTableModule } from '@angular/material/table';
import { Subject, catchError, interval, merge, of, startWith, switchMap, takeUntil } from 'rxjs';
import { Alerta, Severidad } from '../../core/models/alerta.model';
import { AlertaService } from '../../core/services/alerta.service';
import { NivelBadge, SeverityBadgeComponent } from '../../shared/severity-badge/severity-badge.component';

const INTERVALO_REFRESCO_MS = 5000;

@Component({
  selector: 'app-alertas-lista',
  standalone: true,
  imports: [CommonModule, MatTableModule, MatButtonModule, MatIconModule, MatProgressSpinnerModule, SeverityBadgeComponent],
  templateUrl: './alertas-lista.component.html',
  styleUrl: './alertas-lista.component.scss',
})
export class AlertasListaComponent implements OnInit, OnDestroy {
  columnas = ['severidad', 'paciente', 'tipo', 'valor', 'estado', 'fecha', 'acciones'];
  alertas: Alerta[] = [];
  cargando = true;

  private readonly refrescoManual$ = new Subject<void>();
  private readonly destroying$ = new Subject<void>();

  constructor(private alertaService: AlertaService, private snackBar: MatSnackBar) {}

  ngOnInit(): void {
    // Se refresca sola cada 5s (para reflejar en vivo lo que llega desde Kafka/kafka-consumer)
    // y tambien cuando se dispara refrescoManual$ (boton "Actualizar" o tras resolver una alerta).
    merge(interval(INTERVALO_REFRESCO_MS).pipe(startWith(0)), this.refrescoManual$)
      .pipe(
        switchMap(() =>
          this.alertaService.listar().pipe(
            catchError(() => of(null))
          )
        ),
        takeUntil(this.destroying$)
      )
      .subscribe((alertas) => {
        this.cargando = false;
        if (alertas) {
          this.alertas = alertas;
        }
      });
  }

  ngOnDestroy(): void {
    this.destroying$.next();
    this.destroying$.complete();
  }

  cargar(): void {
    this.cargando = true;
    this.refrescoManual$.next();
  }

  resolver(alerta: Alerta): void {
    this.alertaService.resolver(alerta.id).subscribe({
      next: () => {
        this.snackBar.open(`Alerta de ${alerta.pacienteNombre} marcada como resuelta`, 'Cerrar', { duration: 3000 });
        this.cargar();
      },
      error: () => this.snackBar.open('No se pudo resolver la alerta', 'Cerrar', { duration: 3000 }),
    });
  }

  nivel(severidad: Severidad): NivelBadge {
    switch (severidad) {
      case 'ROJO':
        return 'rojo';
      case 'AMARILLO':
        return 'amarillo';
      default:
        return 'verde';
    }
  }
}
