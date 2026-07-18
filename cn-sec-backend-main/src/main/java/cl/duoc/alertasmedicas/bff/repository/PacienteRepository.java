package cl.duoc.alertasmedicas.bff.repository;

import cl.duoc.alertasmedicas.bff.domain.EstadoPaciente;
import cl.duoc.alertasmedicas.bff.domain.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PacienteRepository extends JpaRepository<Paciente, Long> {
	long countByEstado(EstadoPaciente estado);
}
