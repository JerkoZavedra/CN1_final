export type Severidad = 'VERDE' | 'AMARILLO' | 'ROJO';
export type EstadoAlerta = 'ACTIVA' | 'RESUELTA';

export interface Alerta {
  id: number;
  pacienteId: number;
  pacienteNombre: string;
  tipo: string;
  severidad: Severidad;
  valor: string;
  mensaje: string;
  estado: EstadoAlerta;
  timestamp: string;
}
