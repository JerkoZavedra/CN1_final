package cl.duoc.alertasmedicas.bff.repository;

import cl.duoc.alertasmedicas.bff.domain.SignosVitales;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SignosVitalesRepository extends JpaRepository<SignosVitales, Long> {
	List<SignosVitales> findTop20ByPacienteIdOrderByTimestampDesc(Long pacienteId);
}
