package cl.duoc.alertasmedicas.bff.dto;

import cl.duoc.alertasmedicas.bff.domain.SignosVitales;

import java.time.LocalDateTime;

public record SignosVitalesDTO(
		Long id,
		Integer frecuenciaCardiaca,
		Integer saturacionOxigeno,
		Double temperatura,
		Integer presionSistolica,
		Integer presionDiastolica,
		LocalDateTime timestamp
) {
	public static SignosVitalesDTO from(SignosVitales s) {
		return new SignosVitalesDTO(s.getId(), s.getFrecuenciaCardiaca(), s.getSaturacionOxigeno(),
				s.getTemperatura(), s.getPresionSistolica(), s.getPresionDiastolica(), s.getTimestamp());
	}
}
