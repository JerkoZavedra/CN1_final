package cl.duoc.alertasmedicas.bff.service;

import cl.duoc.alertasmedicas.bff.domain.EstadoPaciente;
import cl.duoc.alertasmedicas.bff.dto.DashboardDTO;
import cl.duoc.alertasmedicas.bff.repository.PacienteRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

@Service
public class DashboardService {

	private final PacienteRepository pacienteRepository;
	private final AlertaService alertaService;
	private final RestTemplate restTemplate;
	private final String kafkaProducerUrl;
	private final String notificationServiceUrl;

	public DashboardService(PacienteRepository pacienteRepository, AlertaService alertaService,
			RestTemplate restTemplate,
			@Value("${app.kafka-producer.base-url}") String kafkaProducerUrl,
			@Value("${app.notification-service.base-url}") String notificationServiceUrl) {
		this.pacienteRepository = pacienteRepository;
		this.alertaService = alertaService;
		this.restTemplate = restTemplate;
		this.kafkaProducerUrl = kafkaProducerUrl;
		this.notificationServiceUrl = notificationServiceUrl;
	}

	public DashboardDTO resumen() {
		return new DashboardDTO(
				pacienteRepository.count(),
				pacienteRepository.countByEstado(EstadoPaciente.CRITICO),
				alertaService.contarActivas(),
				alertaService.contarResueltas(),
				verificarSalud(kafkaProducerUrl, alertaService.huboEventoReciente()),
				verificarSalud(notificationServiceUrl, alertaService.huboEventoReciente()),
				alertaService.eventosRecibidos()
		);
	}

	private String verificarSalud(String baseUrl, boolean huboEventoReciente) {
		try {
			restTemplate.getForEntity(baseUrl + "/actuator/health", String.class);
			return huboEventoReciente ? "ACTIVO" : "CONECTADO";
		} catch (RestClientException e) {
			return "DESCONOCIDO";
		}
	}
}
