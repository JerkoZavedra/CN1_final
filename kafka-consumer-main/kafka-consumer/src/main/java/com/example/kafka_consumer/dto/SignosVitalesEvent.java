package com.example.kafka_consumer.dto;

import java.time.Instant;

public class SignosVitalesEvent {

	private Long pacienteId;
	private Integer frecuenciaCardiaca;
	private Integer saturacionOxigeno;
	private Double temperatura;
	private Integer presionSistolica;
	private Integer presionDiastolica;
	private Instant timestamp;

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
