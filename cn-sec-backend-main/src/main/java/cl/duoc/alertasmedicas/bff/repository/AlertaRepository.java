package cl.duoc.alertasmedicas.bff.repository;

import cl.duoc.alertasmedicas.bff.domain.Alerta;
import cl.duoc.alertasmedicas.bff.domain.EstadoAlerta;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AlertaRepository extends JpaRepository<Alerta, Long> {
	long countByEstado(EstadoAlerta estado);

	List<Alerta> findByPacienteIdOrderByTimestampDesc(Long pacienteId);

	List<Alerta> findAllByOrderByTimestampDesc();
}
