package com.example.kafka_consumer.client;

import com.example.kafka_consumer.dto.ResultadoEvaluacion;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

/**
 * Dispara la notificacion discreta (medico / enfermeria / auditoria) hacia
 * notification-service, que es quien realmente publica en RabbitMQ.
 */
@Component
public class NotificationClient {

	private static final Logger log = LoggerFactory.getLogger(NotificationClient.class);

	private final RestTemplate restTemplate;
	private final String notificationBaseUrl;

	public NotificationClient(RestTemplate restTemplate, @Value("${app.notification-service.base-url}") String notificationBaseUrl) {
		this.restTemplate = restTemplate;
		this.notificationBaseUrl = notificationBaseUrl;
	}

	public void notificar(ResultadoEvaluacion resultado) {
		try {
			Map<String, Object> body = Map.of(
					"pacienteId", resultado.getSignos().getPacienteId(),
					"severidad", resultado.getSeveridad().name(),
					"tipo", resultado.getTipo(),
					"mensaje", resultado.getMensaje()
			);
			restTemplate.postForEntity(notificationBaseUrl + "/api/notificaciones", body, Void.class);
		} catch (RestClientException e) {
			log.error("No se pudo enviar la notificacion a notification-service: {}", e.getMessage());
		}
	}
}
