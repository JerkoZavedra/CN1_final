package com.example.kafka_producer.service;

import com.example.kafka_producer.dto.SignosVitalesEvent;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaProducerService {

	private static final Logger log = LoggerFactory.getLogger(KafkaProducerService.class);

	private final KafkaTemplate<String, String> kafkaTemplate;
	private final ObjectMapper objectMapper;
	private final String topic;

	public KafkaProducerService(KafkaTemplate<String, String> kafkaTemplate, ObjectMapper objectMapper,
			@Value("${app.kafka.topic.vital-signs}") String topic) {
		this.kafkaTemplate = kafkaTemplate;
		this.objectMapper = objectMapper;
		this.topic = topic;
	}

	public void publicar(SignosVitalesEvent evento) {
		String payload;
		try {
			payload = objectMapper.writeValueAsString(evento);
		} catch (JsonProcessingException e) {
			throw new IllegalArgumentException("No se pudo serializar el evento de signos vitales", e);
		}

		String key = String.valueOf(evento.getPacienteId());

		kafkaTemplate.send(topic, key, payload).whenComplete((result, ex) -> {
			if (ex != null) {
				log.error("Error al publicar en topic {}: {}", topic, ex.getMessage(), ex);
			} else {
				log.info("Publicado en topic={} partition={} offset={}", result.getRecordMetadata().topic(),
						result.getRecordMetadata().partition(), result.getRecordMetadata().offset());
			}
		});
	}
}
