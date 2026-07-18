package com.example.notification.controller;

import com.example.notification.dto.NotificacionRequest;
import com.example.notification.service.NotificacionService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

/**
 * Lo invoca kafka-consumer-main cuando una alerta requiere notificacion
 * (severidad AMARILLO o ROJO). No esta expuesto por el API Gateway.
 */
@RestController
public class NotificacionController {

	private final NotificacionService notificacionService;

	public NotificacionController(NotificacionService notificacionService) {
		this.notificacionService = notificacionService;
	}

	@PostMapping("/api/notificaciones")
	public ResponseEntity<Void> notificar(@Valid @RequestBody NotificacionRequest request) {
		notificacionService.procesar(request);
		return ResponseEntity.accepted().build();
	}
}
