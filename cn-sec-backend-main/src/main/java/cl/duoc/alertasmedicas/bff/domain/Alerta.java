package cl.duoc.alertasmedicas.bff.domain;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "ALERTAS")
public class Alerta {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne(optional = false)
	@JoinColumn(name = "paciente_id")
	private Paciente paciente;

	@Column(nullable = false)
	private String tipo;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private Severidad severidad;

	private String valor;

	private String mensaje;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private EstadoAlerta estado = EstadoAlerta.ACTIVA;

	@Column(nullable = false)
	private LocalDateTime timestamp = LocalDateTime.now();

	public Alerta() {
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

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public Severidad getSeveridad() {
		return severidad;
	}

	public void setSeveridad(Severidad severidad) {
		this.severidad = severidad;
	}

	public String getValor() {
		return valor;
	}

	public void setValor(String valor) {
		this.valor = valor;
	}

	public String getMensaje() {
		return mensaje;
	}

	public void setMensaje(String mensaje) {
		this.mensaje = mensaje;
	}

	public EstadoAlerta getEstado() {
		return estado;
	}

	public void setEstado(EstadoAlerta estado) {
		this.estado = estado;
	}

	public LocalDateTime getTimestamp() {
		return timestamp;
	}
}
