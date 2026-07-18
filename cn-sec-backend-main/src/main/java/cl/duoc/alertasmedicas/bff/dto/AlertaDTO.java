package cl.duoc.alertasmedicas.bff.dto;

import cl.duoc.alertasmedicas.bff.domain.Alerta;
import cl.duoc.alertasmedicas.bff.domain.EstadoAlerta;
import cl.duoc.alertasmedicas.bff.domain.Severidad;

import java.time.LocalDateTime;

public record AlertaDTO(
		Long id,
		Long pacienteId,
		String pacienteNombre,
		String tipo,
		Severidad severidad,
		String valor,
		String mensaje,
		EstadoAlerta estado,
		LocalDateTime timestamp
) {
	public static AlertaDTO from(Alerta a) {
		return new AlertaDTO(a.getId(), a.getPaciente().getId(), a.getPaciente().getNombre(), a.getTipo(),
				a.getSeveridad(), a.getValor(), a.getMensaje(), a.getEstado(), a.getTimestamp());
	}
}
