package cl.duoc.alertasmedicas.bff.dto;

import cl.duoc.alertasmedicas.bff.domain.EstadoPaciente;
import cl.duoc.alertasmedicas.bff.domain.Paciente;

import java.time.LocalDateTime;

public record PacienteDTO(
		Long id,
		String nombre,
		String rut,
		Integer edad,
		String habitacion,
		String diagnostico,
		EstadoPaciente estado,
		LocalDateTime fechaIngreso
) {
	public static PacienteDTO from(Paciente p) {
		return new PacienteDTO(p.getId(), p.getNombre(), p.getRut(), p.getEdad(), p.getHabitacion(),
				p.getDiagnostico(), p.getEstado(), p.getFechaIngreso());
	}
}
