package cl.duoc.alertasmedicas.bff.controller;

import cl.duoc.alertasmedicas.bff.dto.AlertaDTO;
import cl.duoc.alertasmedicas.bff.service.AlertaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/alertas")
public class AlertaController {

	private final AlertaService alertaService;

	public AlertaController(AlertaService alertaService) {
		this.alertaService = alertaService;
	}

	@GetMapping
	public List<AlertaDTO> listar() {
		return alertaService.listar();
	}

	@PatchMapping("/{id}/resolver")
	public AlertaDTO resolver(@PathVariable Long id) {
		return alertaService.resolver(id);
	}
}
