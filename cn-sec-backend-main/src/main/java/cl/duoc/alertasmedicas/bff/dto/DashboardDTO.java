package cl.duoc.alertasmedicas.bff.dto;

public record DashboardDTO(
		long pacientesMonitoreados,
		long pacientesCriticos,
		long alertasActivas,
		long alertasResueltas,
		String estadoKafka,
		String estadoRabbitMQ,
		long eventosRecibidos
) {
}
