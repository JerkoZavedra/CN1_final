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
 * Llama al endpoint interno del BFF para persistir la alerta en Oracle.
 * El BFF es el unico duenio de la persistencia (single source of truth).
 */
@Component
public class BffClient {

	private static final Logger log = LoggerFactory.getLogger(BffClient.class);

	private final RestTemplate restTemplate;
	private final String bffBaseUrl;

	public BffClient(RestTemplate restTemplate, @Value("${app.bff.base-url}") String bffBaseUrl) {
		this.restTemplate = restTemplate;
		this.bffBaseUrl = bffBaseUrl;
	}

	public void registrarAlerta(ResultadoEvaluacion resultado) {
		try {
			Map<String, Object> body = Map.of(
					"pacienteId", resultado.getSignos().getPacienteId(),
					"tipo", resultado.getTipo(),
					"severidad", resultado.getSeveridad().name(),
					"valor", resultado.getValor(),
					"mensaje", resultado.getMensaje()
			);
			restTemplate.postForEntity(bffBaseUrl + "/internal/alertas", body, Void.class);
		} catch (RestClientException e) {
			log.error("No se pudo registrar la alerta en el BFF: {}", e.getMessage());
		}
	}
}
