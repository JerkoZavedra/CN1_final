package cl.duoc.alertasmedicas.bff.controller;

import cl.duoc.alertasmedicas.bff.dto.AlertaDTO;
import cl.duoc.alertasmedicas.bff.dto.AlertaInternaRequest;
import cl.duoc.alertasmedicas.bff.service.AlertaService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Endpoint interno: solo lo llama kafka-consumer-main dentro de la red de Docker.
 * No esta expuesto por el API Gateway hacia el frontend.
 */
@RestController
@RequestMapping("/internal/alertas")
public class InternalAlertaController {

	private final AlertaService alertaService;

	public InternalAlertaController(AlertaService alertaService) {
		this.alertaService = alertaService;
	}

	@PostMapping
	public AlertaDTO registrar(@Valid @RequestBody AlertaInternaRequest request) {
		return alertaService.registrarDesdeConsumer(request);
	}
}
