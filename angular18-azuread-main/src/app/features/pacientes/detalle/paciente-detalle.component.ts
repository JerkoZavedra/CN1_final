import { CommonModule } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, RouterLink } from '@angular/router';
import { MatButtonModule } from '@angular/material/button';
import { MatIconModule } from '@angular/material/icon';
import { MatProgressSpinnerModule } from '@angular/material/progress-spinner';
import { MatTableModule } from '@angular/material/table';
import { EstadoPaciente, PacienteDetalle } from '../../../core/models/paciente.model';
import { Severidad } from '../../../core/models/alerta.model';
import { PacienteService } from '../../../core/services/paciente.service';
import { NivelBadge, SeverityBadgeComponent } from '../../../shared/severity-badge/severity-badge.component';

@Component({
  selector: 'app-paciente-detalle',
  standalone: true,
  imports: [
    CommonModule,
    RouterLink,
    MatButtonModule,
    MatIconModule,
    MatProgressSpinnerModule,
    MatTableModule,
    SeverityBadgeComponent,
  ],
  templateUrl: './paciente-detalle.component.html',
  styleUrl: './paciente-detalle.component.scss',
})
export class PacienteDetalleComponent implements OnInit {
  detalle: PacienteDetalle | null = null;
  cargando = true;
  error = false;

  columnasSignos = ['timestamp', 'frecuenciaCardiaca', 'saturacionOxigeno', 'temperatura', 'presion'];

  constructor(private route: ActivatedRoute, private pacienteService: PacienteService) {}

  ngOnInit(): void {
    const id = Number(this.route.snapshot.paramMap.get('id'));
    this.pacienteService.detalle(id).subscribe({
      next: (detalle) => {
        this.detalle = detalle;
        this.cargando = false;
      },
      error: () => {
        this.error = true;
        this.cargando = false;
      },
    });
  }

  nivelEstado(estado: EstadoPaciente): NivelBadge {
    switch (estado) {
      case 'CRITICO':
        return 'rojo';
      case 'OBSERVACION':
        return 'amarillo';
      default:
        return 'verde';
    }
  }

  nivelSeveridad(severidad: Severidad): NivelBadge {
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
