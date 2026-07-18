import { CommonModule } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { MatButtonModule } from '@angular/material/button';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatIconModule } from '@angular/material/icon';
import { MatInputModule } from '@angular/material/input';
import { MatSelectModule } from '@angular/material/select';
import { Paciente } from '../../core/models/paciente.model';
import { SimulacionResponse } from '../../core/models/simulacion.model';
import { PacienteService } from '../../core/services/paciente.service';
import { SimulacionService } from '../../core/services/simulacion.service';

@Component({
  selector: 'app-simulacion',
  standalone: true,
  imports: [
    CommonModule,
    ReactiveFormsModule,
    MatFormFieldModule,
    MatInputModule,
    MatSelectModule,
    MatButtonModule,
    MatIconModule,
  ],
  templateUrl: './simulacion.component.html',
  styleUrl: './simulacion.component.scss',
})
export class SimulacionComponent implements OnInit {
  pacientes: Paciente[] = [];
  cargandoPacientes = true;
  errorPacientes = false;
  enviando = false;
  resultado: SimulacionResponse | null = null;
  error = false;

  formulario = this.fb.group({
    pacienteId: [null as number | null, Validators.required],
    frecuenciaCardiaca: [80, [Validators.required, Validators.min(20), Validators.max(220)]],
    saturacionOxigeno: [98, [Validators.required, Validators.min(50), Validators.max(100)]],
    temperatura: [36.5, [Validators.required, Validators.min(30), Validators.max(43)]],
    presionSistolica: [120, [Validators.required, Validators.min(50), Validators.max(220)]],
    presionDiastolica: [80, [Validators.required, Validators.min(30), Validators.max(150)]],
  });

  constructor(private fb: FormBuilder, private pacienteService: PacienteService, private simulacionService: SimulacionService) {}

  ngOnInit(): void {
    this.pacienteService.listar().subscribe({
      next: (pacientes) => {
        this.pacientes = pacientes;
        this.cargandoPacientes = false;
      },
      error: (err) => {
        console.error('No se pudo cargar la lista de pacientes para la simulación', err);
        this.errorPacientes = true;
        this.cargandoPacientes = false;
      },
    });
  }

  rellenarCasoNormal(): void {
    this.formulario.patchValue({
      frecuenciaCardiaca: 78,
      saturacionOxigeno: 98,
      temperatura: 36.6,
      presionSistolica: 118,
      presionDiastolica: 76,
    });
  }

  rellenarCasoCritico(): void {
    this.formulario.patchValue({
      frecuenciaCardiaca: 142,
      saturacionOxigeno: 86,
      temperatura: 39.4,
      presionSistolica: 190,
      presionDiastolica: 110,
    });
  }

  enviar(): void {
    if (this.formulario.invalid) {
      this.formulario.markAllAsTouched();
      return;
    }

    this.enviando = true;
    this.resultado = null;
    this.error = false;

    this.simulacionService.simular(this.formulario.getRawValue() as any).subscribe({
      next: (respuesta) => {
        this.resultado = respuesta;
        this.enviando = false;
      },
      error: () => {
        this.error = true;
        this.enviando = false;
      },
    });
  }
}
