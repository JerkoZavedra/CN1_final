import { Alerta } from './alerta.model';

export type EstadoPaciente = 'ESTABLE' | 'OBSERVACION' | 'CRITICO';

export interface Paciente {
  id: number;
  nombre: string;
  rut: string;
  edad: number;
  habitacion: string;
  diagnostico: string;
  estado: EstadoPaciente;
  fechaIngreso: string;
}

export interface SignosVitales {
  id: number;
  frecuenciaCardiaca: number;
  saturacionOxigeno: number;
  temperatura: number;
  presionSistolica: number;
  presionDiastolica: number;
  timestamp: string;
}

export interface PacienteDetalle {
  paciente: Paciente;
  historialSignosVitales: SignosVitales[];
  alertas: Alerta[];
}
