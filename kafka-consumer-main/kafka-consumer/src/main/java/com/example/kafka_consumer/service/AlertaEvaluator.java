package com.example.kafka_consumer.service;

import com.example.kafka_consumer.dto.ResultadoEvaluacion;
import com.example.kafka_consumer.dto.Severidad;
import com.example.kafka_consumer.dto.SignosVitalesEvent;
import org.springframework.stereotype.Component;

/**
 * Evalua los signos vitales contra umbrales clinicos simples y determina
 * la severidad global (el peor hallazgo entre los 4 parametros).
 */
@Component
public class AlertaEvaluator {

	public ResultadoEvaluacion evaluar(SignosVitalesEvent signos) {
		Hallazgo peor = Hallazgo.VERDE;

		Hallazgo fc = evaluarFrecuenciaCardiaca(signos.getFrecuenciaCardiaca());
		Hallazgo sat = evaluarSaturacion(signos.getSaturacionOxigeno());
		Hallazgo temp = evaluarTemperatura(signos.getTemperatura());
		Hallazgo pa = evaluarPresion(signos.getPresionSistolica());

		for (Hallazgo h : new Hallazgo[] { fc, sat, temp, pa }) {
			if (h.severidad.ordinal() > peor.severidad.ordinal()) {
				peor = h;
			}
		}

		return new ResultadoEvaluacion(signos, peor.severidad, peor.tipo, peor.valor, peor.mensaje);
	}

	private Hallazgo evaluarFrecuenciaCardiaca(Integer fc) {
		if (fc == null) return Hallazgo.VERDE;
		String valor = fc + " lpm";
		if (fc < 50 || fc > 130) {
			return new Hallazgo(Severidad.ROJO, "Frecuencia cardiaca", valor, "Frecuencia cardiaca fuera de rango critico (" + valor + ")");
		}
		if (fc < 60 || fc > 100) {
			return new Hallazgo(Severidad.AMARILLO, "Frecuencia cardiaca", valor, "Frecuencia cardiaca fuera de rango normal (" + valor + ")");
		}
		return Hallazgo.VERDE;
	}

	private Hallazgo evaluarSaturacion(Integer sat) {
		if (sat == null) return Hallazgo.VERDE;
		String valor = sat + "%";
		if (sat < 90) {
			return new Hallazgo(Severidad.ROJO, "Saturacion de oxigeno", valor, "Saturacion de oxigeno critica (" + valor + ")");
		}
		if (sat < 95) {
			return new Hallazgo(Severidad.AMARILLO, "Saturacion de oxigeno", valor, "Saturacion de oxigeno baja (" + valor + ")");
		}
		return Hallazgo.VERDE;
	}

	private Hallazgo evaluarTemperatura(Double temp) {
		if (temp == null) return Hallazgo.VERDE;
		String valor = temp + " C";
		if (temp < 35 || temp > 39) {
			return new Hallazgo(Severidad.ROJO, "Temperatura", valor, "Temperatura corporal critica (" + valor + ")");
		}
		if (temp < 36 || temp > 37.5) {
			return new Hallazgo(Severidad.AMARILLO, "Temperatura", valor, "Temperatura corporal fuera de rango (" + valor + ")");
		}
		return Hallazgo.VERDE;
	}

	private Hallazgo evaluarPresion(Integer sistolica) {
		if (sistolica == null) return Hallazgo.VERDE;
		String valor = sistolica + " mmHg";
		if (sistolica < 80 || sistolica > 180) {
			return new Hallazgo(Severidad.ROJO, "Presion arterial", valor, "Presion arterial critica (" + valor + ")");
		}
		if (sistolica < 90 || sistolica > 140) {
			return new Hallazgo(Severidad.AMARILLO, "Presion arterial", valor, "Presion arterial fuera de rango (" + valor + ")");
		}
		return Hallazgo.VERDE;
	}

	private static final class Hallazgo {
		static final Hallazgo VERDE = new Hallazgo(Severidad.VERDE, "Signos vitales", "", "Dentro de rango normal");

		final Severidad severidad;
		final String tipo;
		final String valor;
		final String mensaje;

		Hallazgo(Severidad severidad, String tipo, String valor, String mensaje) {
			this.severidad = severidad;
			this.tipo = tipo;
			this.valor = valor;
			this.mensaje = mensaje;
		}
	}
}
