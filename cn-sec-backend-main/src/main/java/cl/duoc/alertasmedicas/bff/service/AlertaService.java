package cl.duoc.alertasmedicas.bff.service;

import cl.duoc.alertasmedicas.bff.domain.Alerta;
import cl.duoc.alertasmedicas.bff.domain.EstadoAlerta;
import cl.duoc.alertasmedicas.bff.domain.EstadoPaciente;
import cl.duoc.alertasmedicas.bff.domain.Paciente;
import cl.duoc.alertasmedicas.bff.domain.Severidad;
import cl.duoc.alertasmedicas.bff.dto.AlertaDTO;
import cl.duoc.alertasmedicas.bff.dto.AlertaInternaRequest;
import cl.duoc.alertasmedicas.bff.repository.AlertaRepository;
import cl.duoc.alertasmedicas.bff.repository.PacienteRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class AlertaService {

	private final AlertaRepository alertaRepository;
	private final PacienteRepository pacienteRepository;
	private final AtomicLong ultimoEventoTimestamp = new AtomicLong(0);
	private final AtomicLong eventosRecibidos = new AtomicLong(0);

	public AlertaService(AlertaRepository alertaRepository, PacienteRepository pacienteRepository) {
		this.alertaRepository = alertaRepository;
		this.pacienteRepository = pacienteRepository;
	}

	public List<AlertaDTO> listar() {
		return alertaRepository.findAllByOrderByTimestampDesc().stream().map(AlertaDTO::from).toList();
	}

	@Transactional
	public AlertaDTO registrarDesdeConsumer(AlertaInternaRequest request) {
		Paciente paciente = pacienteRepository.findById(request.pacienteId())
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Paciente no encontrado"));

		Alerta alerta = new Alerta();
		alerta.setPaciente(paciente);
		alerta.setTipo(request.tipo());
		alerta.setSeveridad(request.severidad());
		alerta.setValor(request.valor());
		alerta.setMensaje(request.mensaje());
		alerta = alertaRepository.save(alerta);

		paciente.setEstado(mapearEstadoPaciente(request.severidad()));
		pacienteRepository.save(paciente);

		eventosRecibidos.incrementAndGet();
		ultimoEventoTimestamp.set(System.currentTimeMillis());

		return AlertaDTO.from(alerta);
	}

	@Transactional
	public AlertaDTO resolver(Long id) {
		Alerta alerta = alertaRepository.findById(id)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Alerta no encontrada"));
		alerta.setEstado(EstadoAlerta.RESUELTA);
		return AlertaDTO.from(alertaRepository.save(alerta));
	}

	private EstadoPaciente mapearEstadoPaciente(Severidad severidad) {
		return switch (severidad) {
			case ROJO -> EstadoPaciente.CRITICO;
			case AMARILLO -> EstadoPaciente.OBSERVACION;
			case VERDE -> EstadoPaciente.ESTABLE;
		};
	}

	public long contarActivas() {
		return alertaRepository.countByEstado(EstadoAlerta.ACTIVA);
	}

	public long contarResueltas() {
		return alertaRepository.countByEstado(EstadoAlerta.RESUELTA);
	}

	public long eventosRecibidos() {
		return eventosRecibidos.get();
	}

	public boolean huboEventoReciente() {
		long ultimo = ultimoEventoTimestamp.get();
		return ultimo > 0 && (System.currentTimeMillis() - ultimo) < java.time.Duration.ofMinutes(5).toMillis();
	}
}
