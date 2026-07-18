package com.example.notification.listener;

import com.example.notification.config.RabbitMQConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class AuditoriaListener {

	private static final Logger log = LoggerFactory.getLogger(AuditoriaListener.class);

	@RabbitListener(queues = RabbitMQConfig.QUEUE_AUDITORIA)
	public void recibir(Map<String, Object> notificacion) {
		log.info("[AUDITORIA] {}", notificacion);
	}
}
