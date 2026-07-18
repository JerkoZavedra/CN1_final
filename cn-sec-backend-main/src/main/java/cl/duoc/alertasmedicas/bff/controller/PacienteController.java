package cl.duoc.alertasmedicas.bff.controller;

import cl.duoc.alertasmedicas.bff.dto.PacienteDTO;
import cl.duoc.alertasmedicas.bff.dto.PacienteDetalleDTO;
import cl.duoc.alertasmedicas.bff.service.PacienteService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/pacientes")
public class PacienteController {

	private final PacienteService pacienteService;

	public PacienteController(PacienteService pacienteService) {
		this.pacienteService = pacienteService;
	}

	@GetMapping
	public List<PacienteDTO> listar() {
		return pacienteService.listar();
	}

	@GetMapping("/{id}")
	public PacienteDetalleDTO detalle(@PathVariable Long id) {
		return pacienteService.detalle(id);
	}
}
