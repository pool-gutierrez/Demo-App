package pe.prc.entity;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToOne;
import javax.persistence.Table;

@Entity
@Table(name = "palabra")
public class PalabraEntity implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer palabraId;
	@Column(nullable = false)
	private String nombre;
	@Column(nullable = false)
	private String traduccion;
	@OneToOne(mappedBy = "palabra")
	private ValidacionEntity validacion;

	public PalabraEntity() {
		// TODO Auto-generated constructor stub
	}

	public PalabraEntity(Integer palabraId, String nombre, String traduccion) {
		this.palabraId = palabraId;
		this.nombre = nombre;
		this.traduccion = traduccion;
	}

	public Integer getPalabraId() {
		return palabraId;
	}

	public void setPalabraId(Integer palabraId) {
		this.palabraId = palabraId;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getTraduccion() {
		return traduccion;
	}

	public void setTraduccion(String traduccion) {
		this.traduccion = traduccion;
	}

	public ValidacionEntity getValidacion() {
		return validacion;
	}

	public void setValidacion(ValidacionEntity validacion) {
		this.validacion = validacion;
	}
}
