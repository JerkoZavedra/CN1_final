package com.example.notification.service;

import com.example.notification.config.RabbitMQConfig;
import com.example.notification.dto.NotificacionRequest;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Map;

@Service
public class NotificacionService {

	private final RabbitTemplate rabbitTemplate;

	public NotificacionService(RabbitTemplate rabbitTemplate) {
		this.rabbitTemplate = rabbitTemplate;
	}

	public void procesar(NotificacionRequest request) {
		String routingKey = "ROJO".equalsIgnoreCase(request.severidad())
				? RabbitMQConfig.ROUTING_MEDICO
				: RabbitMQConfig.ROUTING_ENFERMERIA;

		Map<String, Object> mensaje = Map.of(
				"pacienteId", request.pacienteId(),
				"severidad", request.severidad(),
				"tipo", request.tipo() == null ? "" : request.tipo(),
				"mensaje", request.mensaje() == null ? "" : request.mensaje(),
				"emitidoEn", Instant.now().toString()
		);

		// El exchange topic reenvia ademas una copia a la cola de auditoria (binding "#").
		rabbitTemplate.convertAndSend(RabbitMQConfig.EXCHANGE, routingKey, mensaje);
	}
}
