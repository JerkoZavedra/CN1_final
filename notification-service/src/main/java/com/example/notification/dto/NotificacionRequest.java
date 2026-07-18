package com.example.notification.dto;

import jakarta.validation.constraints.NotNull;

public record NotificacionRequest(
		@NotNull Long pacienteId,
		@NotNull String severidad,
		String tipo,
		String mensaje
) {
}
