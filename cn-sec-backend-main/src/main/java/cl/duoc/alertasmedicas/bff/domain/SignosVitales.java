package cl.duoc.alertasmedicas.bff.domain;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "SIGNOS_VITALES")
public class SignosVitales {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne(optional = false)
	@JoinColumn(name = "paciente_id")
	private Paciente paciente;

	@Column(name = "frecuencia_cardiaca")
	private Integer frecuenciaCardiaca;

	@Column(name = "saturacion_oxigeno")
	private Integer saturacionOxigeno;

	private Double temperatura;

	@Column(name = "presion_sistolica")
	private Integer presionSistolica;

	@Column(name = "presion_diastolica")
	private Integer presionDiastolica;

	@Column(nullable = false)
	private LocalDateTime timestamp = LocalDateTime.now();

	public SignosVitales() {
	}

	public Long getId() {
		return id;
	}

	public Paciente getPaciente() {
		return paciente;
	}

	public void setPaciente(Paciente paciente) {
		this.paciente = paciente;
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

	public LocalDateTime getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(LocalDateTime timestamp) {
		this.timestamp = timestamp;
	}
}
