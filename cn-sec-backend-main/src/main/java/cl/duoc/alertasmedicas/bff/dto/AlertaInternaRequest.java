package cl.duoc.alertasmedicas.bff.dto;

import cl.duoc.alertasmedicas.bff.domain.Severidad;
import jakarta.validation.constraints.NotNull;

/**
 * Payload que envia kafka-consumer-main (via REST interno) cuando detecta
 * que un signo vital sobrepasa un umbral clinico.
 */
public record AlertaInternaRequest(
		@NotNull Long pacienteId,
		@NotNull String tipo,
		@NotNull Severidad severidad,
		String valor,
		String mensaje
) {
}
