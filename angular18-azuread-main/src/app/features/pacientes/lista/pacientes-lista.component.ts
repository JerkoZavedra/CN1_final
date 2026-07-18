import { CommonModule } from '@angular/common';
import { Component, OnInit, ViewChild } from '@angular/core';
import { RouterLink } from '@angular/router';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatIconModule } from '@angular/material/icon';
import { MatInputModule } from '@angular/material/input';
import { MatProgressSpinnerModule } from '@angular/material/progress-spinner';
import { MatSort, MatSortModule } from '@angular/material/sort';
import { MatTableDataSource, MatTableModule } from '@angular/material/table';
import { MatButtonModule } from '@angular/material/button';
import { EstadoPaciente, Paciente } from '../../../core/models/paciente.model';
import { PacienteService } from '../../../core/services/paciente.service';
import { NivelBadge, SeverityBadgeComponent } from '../../../shared/severity-badge/severity-badge.component';

@Component({
  selector: 'app-pacientes-lista',
  standalone: true,
  imports: [
    CommonModule,
    RouterLink,
    MatFormFieldModule,
    MatInputModule,
    MatIconModule,
    MatTableModule,
    MatSortModule,
    MatButtonModule,
    MatProgressSpinnerModule,
    SeverityBadgeComponent,
  ],
  templateUrl: './pacientes-lista.component.html',
  styleUrl: './pacientes-lista.component.scss',
})
export class PacientesListaComponent implements OnInit {
  columnas = ['nombre', 'rut', 'edad', 'habitacion', 'diagnostico', 'estado', 'acciones'];
  dataSource = new MatTableDataSource<Paciente>([]);
  cargando = true;

  @ViewChild(MatSort) sort!: MatSort;

  constructor(private pacienteService: PacienteService) {}

  ngOnInit(): void {
    this.pacienteService.listar().subscribe({
      next: (pacientes) => {
        this.dataSource.data = pacientes;
        this.dataSource.filterPredicate = (paciente, filtro) =>
          `${paciente.nombre} ${paciente.rut} ${paciente.habitacion}`.toLowerCase().includes(filtro);
        this.cargando = false;
      },
      error: () => (this.cargando = false),
    });
  }

  ngAfterViewInit(): void {
    this.dataSource.sort = this.sort;
  }

  buscar(valor: string): void {
    this.dataSource.filter = valor.trim().toLowerCase();
  }

  nivel(estado: EstadoPaciente): NivelBadge {
    switch (estado) {
      case 'CRITICO':
        return 'rojo';
      case 'OBSERVACION':
        return 'amarillo';
      default:
        return 'verde';
    }
  }
}
