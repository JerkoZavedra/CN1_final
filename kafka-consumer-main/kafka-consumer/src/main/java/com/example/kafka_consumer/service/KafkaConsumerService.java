package com.example.kafka_consumer.service;

import com.example.kafka_consumer.client.BffClient;
import com.example.kafka_consumer.client.NotificationClient;
import com.example.kafka_consumer.dto.ResultadoEvaluacion;
import com.example.kafka_consumer.dto.Severidad;
import com.example.kafka_consumer.dto.SignosVitalesEvent;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class KafkaConsumerService {

	private static final Logger log = LoggerFactory.getLogger(KafkaConsumerService.class);

	private final ObjectMapper objectMapper;
	private final AlertaEvaluator alertaEvaluator;
	private final BffClient bffClient;
	private final NotificationClient notificationClient;
	private final KafkaTemplate<String, String> kafkaTemplate;
	private final String processedTopic;
	private final String criticalTopic;

	public KafkaConsumerService(ObjectMapper objectMapper, AlertaEvaluator alertaEvaluator, BffClient bffClient,
			NotificationClient notificationClient, KafkaTemplate<String, String> kafkaTemplate,
			@Value("${app.kafka.topic.processed-vital-signs}") String processedTopic,
			@Value("${app.kafka.topic.critical-alerts}") String criticalTopic) {
		this.objectMapper = objectMapper;
		this.alertaEvaluator = alertaEvaluator;
		this.bffClient = bffClient;
		this.notificationClient = notificationClient;
		this.kafkaTemplate = kafkaTemplate;
		this.processedTopic = processedTopic;
		this.criticalTopic = criticalTopic;
	}

	@KafkaListener(topics = "${app.kafka.topic.vital-signs}", groupId = "${spring.kafka.consumer.group-id}")
	public void consume(String payload) {
		SignosVitalesEvent signos;
		try {
			signos = objectMapper.readValue(payload, SignosVitalesEvent.class);
		} catch (Exception e) {
			log.error("Mensaje invalido en topic vital-signs: {}", e.getMessage());
			return;
		}

		ResultadoEvaluacion resultado = alertaEvaluator.evaluar(signos);
		log.info("Paciente {} evaluado -> severidad={}", signos.getPacienteId(), resultado.getSeveridad());

		publicarProcesado(resultado);

		if (resultado.getSeveridad() == Severidad.VERDE) {
			return;
		}

		bffClient.registrarAlerta(resultado);
		notificationClient.notificar(resultado);

		if (resultado.getSeveridad() == Severidad.ROJO) {
			publicarCritico(resultado);
		}
	}

	private void publicarProcesado(ResultadoEvaluacion resultado) {
		try {
			Map<String, Object> evento = Map.of(
					"pacienteId", resultado.getSignos().getPacienteId(),
					"severidad", resultado.getSeveridad().name(),
					"tipo", resultado.getTipo(),
					"mensaje", resultado.getMensaje()
			);
			kafkaTemplate.send(processedTopic, String.valueOf(resultado.getSignos().getPacienteId()),
					objectMapper.writeValueAsString(evento));
		} catch (Exception e) {
			log.error("No se pudo publicar en {}: {}", processedTopic, e.getMessage());
		}
	}

	private void publicarCritico(ResultadoEvaluacion resultado) {
		try {
			Map<String, Object> evento = Map.of(
					"pacienteId", resultado.getSignos().getPacienteId(),
					"tipo", resultado.getTipo(),
					"valor", resultado.getValor(),
					"mensaje", resultado.getMensaje()
			);
			kafkaTemplate.send(criticalTopic, String.valueOf(resultado.getSignos().getPacienteId()),
					objectMapper.writeValueAsString(evento));
		} catch (Exception e) {
			log.error("No se pudo publicar en {}: {}", criticalTopic, e.getMessage());
		}
	}
}
