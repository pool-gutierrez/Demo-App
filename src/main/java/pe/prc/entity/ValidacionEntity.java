package pe.prc.entity;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.ForeignKey;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;

@Entity
@Table(name = "validacion")
public class ValidacionEntity implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer validacionId;
	@Column(nullable = false)
	private String traduccion;
	@Column(nullable = false)
	private Boolean estado;
	@OneToOne
	@JoinColumn(name = "palabra_id", nullable = false, foreignKey = @ForeignKey(foreignKeyDefinition = "foreign key(palabra_id) references palabra(palabra_id)"))
	private PalabraEntity palabra;
	
	public ValidacionEntity() {
		// TODO Auto-generated constructor stub
	}

	public ValidacionEntity(Integer validacionId, String traduccion, Boolean estado) {
		this.traduccion = traduccion;
		this.validacionId = validacionId;
		this.estado = estado;
	}

	public Integer getValidacionId() {
		return validacionId;
	}

	public void setValidacionId(Integer validacionId) {
		this.validacionId = validacionId;
	}

	public Boolean getEstado() {
		return estado;
	}

	public void setEstado(Boolean estado) {
		this.estado = estado;
	}

	public PalabraEntity getPalabra() {
		return palabra;
	}

	public void setPalabra(PalabraEntity palabra) {
		this.palabra = palabra;
	}

	public String getTraduccion() {
		return traduccion;
	}

	public void setTraduccion(String traduccion) {
		this.traduccion = traduccion;
	}
}
