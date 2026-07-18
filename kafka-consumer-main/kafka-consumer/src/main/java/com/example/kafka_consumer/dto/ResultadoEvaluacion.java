package com.example.kafka_consumer.dto;

public class ResultadoEvaluacion {

	private final SignosVitalesEvent signos;
	private final Severidad severidad;
	private final String tipo;
	private final String valor;
	private final String mensaje;

	public ResultadoEvaluacion(SignosVitalesEvent signos, Severidad severidad, String tipo, String valor, String mensaje) {
		this.signos = signos;
		this.severidad = severidad;
		this.tipo = tipo;
		this.valor = valor;
		this.mensaje = mensaje;
	}

	public SignosVitalesEvent getSignos() {
		return signos;
	}

	public Severidad getSeveridad() {
		return severidad;
	}

	public String getTipo() {
		return tipo;
	}

	public String getValor() {
		return valor;
	}

	public String getMensaje() {
		return mensaje;
	}
}
