package cl.duoc.alertasmedicas.bff.dto;

import java.util.List;

public record PacienteDetalleDTO(
		PacienteDTO paciente,
		List<SignosVitalesDTO> historialSignosVitales,
		List<AlertaDTO> alertas
) {
}
