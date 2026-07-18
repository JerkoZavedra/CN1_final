package com.example.notification.config;

import org.springframework.amqp.core.*;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * RabbitMQ se usa aqui para tareas discretas (no para streaming, eso es Kafka):
 * notificar al medico, notificar a enfermeria y dejar registro de auditoria.
 * Un exchange de tipo topic distribuye por routing key, y la cola de auditoria
 * se suscribe a "#" para quedar con copia de todo lo que pasa por el exchange.
 */
@Configuration
public class RabbitMQConfig {

	public static final String EXCHANGE = "notificaciones.exchange";
	public static final String QUEUE_MEDICO = "notificaciones.medico";
	public static final String QUEUE_ENFERMERIA = "notificaciones.enfermeria";
	public static final String QUEUE_AUDITORIA = "auditoria";

	public static final String ROUTING_MEDICO = "medico";
	public static final String ROUTING_ENFERMERIA = "enfermeria";

	@Bean
	public TopicExchange notificacionesExchange() {
		return new TopicExchange(EXCHANGE, true, false);
	}

	@Bean
	public Queue colaMedico() {
		return new Queue(QUEUE_MEDICO, true);
	}

	@Bean
	public Queue colaEnfermeria() {
		return new Queue(QUEUE_ENFERMERIA, true);
	}

	@Bean
	public Queue colaAuditoria() {
		return new Queue(QUEUE_AUDITORIA, true);
	}

	@Bean
	public Binding bindingMedico() {
		return BindingBuilder.bind(colaMedico()).to(notificacionesExchange()).with(ROUTING_MEDICO);
	}

	@Bean
	public Binding bindingEnfermeria() {
		return BindingBuilder.bind(colaEnfermeria()).to(notificacionesExchange()).with(ROUTING_ENFERMERIA);
	}

	@Bean
	public Binding bindingAuditoria() {
		return BindingBuilder.bind(colaAuditoria()).to(notificacionesExchange()).with("#");
	}

	@Bean
	public MessageConverter jsonMessageConverter() {
		return new Jackson2JsonMessageConverter();
	}
}
