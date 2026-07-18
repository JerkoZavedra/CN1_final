package cl.duoc.alertasmedicas.bff.service;

import cl.duoc.alertasmedicas.bff.domain.Paciente;
import cl.duoc.alertasmedicas.bff.domain.SignosVitales;
import cl.duoc.alertasmedicas.bff.dto.SimulacionRequest;
import cl.duoc.alertasmedicas.bff.repository.PacienteRepository;
import cl.duoc.alertasmedicas.bff.repository.SignosVitalesRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.server.ResponseStatusException;

import java.util.Map;

/**
 * Persiste la lectura simulada y dispara el evento hacia kafka-producer-main,
 * que es quien realmente publica en el topic "vital-signs".
 */
@Service
public class SimulacionService {

	private final PacienteRepository pacienteRepository;
	private final SignosVitalesRepository signosVitalesRepository;
	private final RestTemplate restTemplate;
	private final String kafkaProducerUrl;

	public SimulacionService(PacienteRepository pacienteRepository, SignosVitalesRepository signosVitalesRepository,
			RestTemplate restTemplate, @Value("${app.kafka-producer.base-url}") String kafkaProducerUrl) {
		this.pacienteRepository = pacienteRepository;
		this.signosVitalesRepository = signosVitalesRepository;
		this.restTemplate = restTemplate;
		this.kafkaProducerUrl = kafkaProducerUrl;
	}

	@Transactional
	public Map<String, Object> simular(SimulacionRequest request) {
		Paciente paciente = pacienteRepository.findById(request.pacienteId())
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Paciente no encontrado"));

		SignosVitales signos = new SignosVitales();
		signos.setPaciente(paciente);
		signos.setFrecuenciaCardiaca(request.frecuenciaCardiaca());
		signos.setSaturacionOxigeno(request.saturacionOxigeno());
		signos.setTemperatura(request.temperatura());
		signos.setPresionSistolica(request.presionSistolica());
		signos.setPresionDiastolica(request.presionDiastolica());
		signosVitalesRepository.save(signos);

		boolean publicadoEnKafka = publicarEnKafka(paciente.getId(), request);

		return Map.of(
				"pacienteId", paciente.getId(),
				"signosVitalesId", signos.getId(),
				"publicadoEnKafka", publicadoEnKafka
		);
	}

	private boolean publicarEnKafka(Long pacienteId, SimulacionRequest request) {
		try {
			Map<String, Object> evento = Map.of(
					"pacienteId", pacienteId,
					"frecuenciaCardiaca", request.frecuenciaCardiaca(),
					"saturacionOxigeno", request.saturacionOxigeno(),
					"temperatura", request.temperatura(),
					"presionSistolica", request.presionSistolica(),
					"presionDiastolica", request.presionDiastolica()
			);
			restTemplate.postForEntity(kafkaProducerUrl + "/api/vital-signs", evento, Void.class);
			return true;
		} catch (RestClientException e) {
			return false;
		}
	}
}
