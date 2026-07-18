package cl.duoc.alertasmedicas.bff.service;

import cl.duoc.alertasmedicas.bff.domain.Paciente;
import cl.duoc.alertasmedicas.bff.dto.AlertaDTO;
import cl.duoc.alertasmedicas.bff.dto.PacienteDTO;
import cl.duoc.alertasmedicas.bff.dto.PacienteDetalleDTO;
import cl.duoc.alertasmedicas.bff.dto.SignosVitalesDTO;
import cl.duoc.alertasmedicas.bff.repository.AlertaRepository;
import cl.duoc.alertasmedicas.bff.repository.PacienteRepository;
import cl.duoc.alertasmedicas.bff.repository.SignosVitalesRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class PacienteService {

	private final PacienteRepository pacienteRepository;
	private final SignosVitalesRepository signosVitalesRepository;
	private final AlertaRepository alertaRepository;

	public PacienteService(PacienteRepository pacienteRepository, SignosVitalesRepository signosVitalesRepository,
			AlertaRepository alertaRepository) {
		this.pacienteRepository = pacienteRepository;
		this.signosVitalesRepository = signosVitalesRepository;
		this.alertaRepository = alertaRepository;
	}

	public List<PacienteDTO> listar() {
		return pacienteRepository.findAll().stream().map(PacienteDTO::from).toList();
	}

	public PacienteDetalleDTO detalle(Long id) {
		Paciente paciente = pacienteRepository.findById(id)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Paciente no encontrado"));

		List<SignosVitalesDTO> historial = signosVitalesRepository
				.findTop20ByPacienteIdOrderByTimestampDesc(id).stream().map(SignosVitalesDTO::from).toList();

		List<AlertaDTO> alertas = alertaRepository.findByPacienteIdOrderByTimestampDesc(id).stream()
				.map(AlertaDTO::from).toList();

		return new PacienteDetalleDTO(PacienteDTO.from(paciente), historial, alertas);
	}
}
