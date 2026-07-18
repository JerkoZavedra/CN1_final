package cl.duoc.alertasmedicas.bff.controller;

import cl.duoc.alertasmedicas.bff.dto.SimulacionRequest;
import cl.duoc.alertasmedicas.bff.service.SimulacionService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/simulacion")
public class SimulacionController {

	private final SimulacionService simulacionService;

	public SimulacionController(SimulacionService simulacionService) {
		this.simulacionService = simulacionService;
	}

	@PostMapping
	public Map<String, Object> simular(@Valid @RequestBody SimulacionRequest request) {
		return simulacionService.simular(request);
	}
}
