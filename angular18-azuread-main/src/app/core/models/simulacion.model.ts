export interface SimulacionRequest {
  pacienteId: number;
  frecuenciaCardiaca: number;
  saturacionOxigeno: number;
  temperatura: number;
  presionSistolica: number;
  presionDiastolica: number;
}

export interface SimulacionResponse {
  pacienteId: number;
  signosVitalesId: number;
  publicadoEnKafka: boolean;
}
