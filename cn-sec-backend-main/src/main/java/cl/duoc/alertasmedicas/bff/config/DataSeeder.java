package cl.duoc.alertasmedicas.bff.config;

import cl.duoc.alertasmedicas.bff.domain.Paciente;
import cl.duoc.alertasmedicas.bff.repository.PacienteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/**
 * Carga pacientes de ejemplo al arrancar, solo si la tabla esta vacia.
 * Util para la demo/presentacion sin depender de un proceso de carga aparte.
 */
@Component
public class DataSeeder implements CommandLineRunner {

	private final PacienteRepository pacienteRepository;

	public DataSeeder(PacienteRepository pacienteRepository) {
		this.pacienteRepository = pacienteRepository;
	}

	@Override
	public void run(String... args) {
		if (pacienteRepository.count() > 0) {
			return;
		}
		pacienteRepository.save(new Paciente("Maria Jose Fuentes", "12.345.678-9", 67, "UCI-101", "Insuficiencia cardiaca"));
		pacienteRepository.save(new Paciente("Pedro Antonio Rojas", "9.876.543-2", 54, "UCI-102", "Post operatorio"));
		pacienteRepository.save(new Paciente("Camila Andrea Soto", "15.222.333-4", 39, "UCI-103", "Neumonia severa"));
		pacienteRepository.save(new Paciente("Jorge Luis Herrera", "8.111.222-5", 72, "UCI-104", "Politraumatismo"));
	}
}
