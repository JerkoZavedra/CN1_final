export interface Dashboard {
  pacientesMonitoreados: number;
  pacientesCriticos: number;
  alertasActivas: number;
  alertasResueltas: number;
  estadoKafka: string;
  estadoRabbitMQ: string;
  eventosRecibidos: number;
}
