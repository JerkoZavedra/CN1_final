package cl.duoc.alertasmedicas.bff.dto;

import jakarta.validation.constraints.NotNull;

public record SimulacionRequest(
		@NotNull Long pacienteId,
		@NotNull Integer frecuenciaCardiaca,
		@NotNull Integer saturacionOxigeno,
		@NotNull Double temperatura,
		@NotNull Integer presionSistolica,
		@NotNull Integer presionDiastolica
) {
}
