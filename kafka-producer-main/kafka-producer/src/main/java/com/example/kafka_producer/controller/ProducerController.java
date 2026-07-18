package com.example.kafka_producer.controller;

import com.example.kafka_producer.dto.SignosVitalesEvent;
import com.example.kafka_producer.service.KafkaProducerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProducerController {

	private final KafkaProducerService producerService;

	public ProducerController(KafkaProducerService producerService) {
		this.producerService = producerService;
	}

	@PostMapping("/api/vital-signs")
	public ResponseEntity<Void> publicar(@RequestBody SignosVitalesEvent evento) {
		producerService.publicar(evento);
		return ResponseEntity.accepted().build();
	}
}
