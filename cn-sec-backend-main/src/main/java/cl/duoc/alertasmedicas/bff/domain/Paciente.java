package cl.duoc.alertasmedicas.bff.domain;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "PACIENTES")
public class Paciente {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false)
	private String nombre;

	@Column(nullable = false, unique = true)
	private String rut;

	private Integer edad;

	private String habitacion;

	private String diagnostico;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private EstadoPaciente estado = EstadoPaciente.ESTABLE;

	@Column(name = "fecha_ingreso", nullable = false)
	private LocalDateTime fechaIngreso = LocalDateTime.now();

	public Paciente() {
	}

	public Paciente(String nombre, String rut, Integer edad, String habitacion, String diagnostico) {
		this.nombre = nombre;
		this.rut = rut;
		this.edad = edad;
		this.habitacion = habitacion;
		this.diagnostico = diagnostico;
	}

	public Long getId() {
		return id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getRut() {
		return rut;
	}

	public void setRut(String rut) {
		this.rut = rut;
	}

	public Integer getEdad() {
		return edad;
	}

	public void setEdad(Integer edad) {
		this.edad = edad;
	}

	public String getHabitacion() {
		return habitacion;
	}

	public void setHabitacion(String habitacion) {
		this.habitacion = habitacion;
	}

	public String getDiagnostico() {
		return diagnostico;
	}

	public void setDiagnostico(String diagnostico) {
		this.diagnostico = diagnostico;
	}

	public EstadoPaciente getEstado() {
		return estado;
	}

	public void setEstado(EstadoPaciente estado) {
		this.estado = estado;
	}

	public LocalDateTime getFechaIngreso() {
		return fechaIngreso;
	}
}
