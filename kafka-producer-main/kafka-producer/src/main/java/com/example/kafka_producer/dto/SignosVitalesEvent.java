package com.example.kafka_producer.dto;

import java.time.Instant;

/**
 * Evento de signos vitales publicado en el topic "vital-signs".
 * Lo construye el BFF a partir de la simulacion y lo consume kafka-consumer-main.
 */
public class SignosVitalesEvent {

	private Long pacienteId;
	private Integer frecuenciaCardiaca;
	private Integer saturacionOxigeno;
	private Double temperatura;
	private Integer presionSistolica;
	private Integer presionDiastolica;
	private Instant timestamp = Instant.now();

	public SignosVitalesEvent() {
	}

	public Long getPacienteId() {
		return pacienteId;
	}

	public void setPacienteId(Long pacienteId) {
		this.pacienteId = pacienteId;
	}

	public Integer getFrecuenciaCardiaca() {
		return frecuenciaCardiaca;
	}

	public void setFrecuenciaCardiaca(Integer frecuenciaCardiaca) {
		this.frecuenciaCardiaca = frecuenciaCardiaca;
	}

	public Integer getSaturacionOxigeno() {
		return saturacionOxigeno;
	}

	public void setSaturacionOxigeno(Integer saturacionOxigeno) {
		this.saturacionOxigeno = saturacionOxigeno;
	}

	public Double getTemperatura() {
		return temperatura;
	}

	public void setTemperatura(Double temperatura) {
		this.temperatura = temperatura;
	}

	public Integer getPresionSistolica() {
		return presionSistolica;
	}

	public void setPresionSistolica(Integer presionSistolica) {
		this.presionSistolica = presionSistolica;
	}

	public Integer getPresionDiastolica() {
		return presionDiastolica;
	}

	public void setPresionDiastolica(Integer presionDiastolica) {
		this.presionDiastolica = presionDiastolica;
	}

	public Instant getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(Instant timestamp) {
		this.timestamp = timestamp;
	}
}
