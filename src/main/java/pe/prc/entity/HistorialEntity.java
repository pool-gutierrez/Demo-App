package pe.prc.entity;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "historial")
public class HistorialEntity implements Serializable {

	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	public Integer historialId;
	@Column
	public String tiempo;
	@Column
	public Integer respuestasCorrectas;
	@Column
	public Integer respuestasIncorrectas;
	@Column
	public Double porcentaje;
	@Column
	public String tipoPractica;
	
	public HistorialEntity() {
		// TODO Auto-generated constructor stub
	}

	public HistorialEntity(String tiempo, Integer respuestasCorrectas,
			Integer respuestasIncorrectas, Double porcentaje, String tipoPractica) {
		this.tiempo = tiempo;
		this.respuestasCorrectas = respuestasCorrectas;
		this.respuestasIncorrectas = respuestasIncorrectas;
		this.porcentaje = porcentaje;
		this.tipoPractica = tipoPractica;
	}

	public Integer getHistorialId() {
		return historialId;
	}

	public void setHistorialId(Integer historialId) {
		this.historialId = historialId;
	}

	public String getTiempo() {
		return tiempo;
	}

	public void setTiempo(String tiempo) {
		this.tiempo = tiempo;
	}

	public Integer getRespuestasCorrectas() {
		return respuestasCorrectas;
	}

	public void setRespuestasCorrectas(Integer respuestasCorrectas) {
		this.respuestasCorrectas = respuestasCorrectas;
	}

	public Integer getRespuestasIncorrectas() {
		return respuestasIncorrectas;
	}

	public void setRespuestasIncorrectas(Integer respuestasIncorrectas) {
		this.respuestasIncorrectas = respuestasIncorrectas;
	}

	public Double getPorcentaje() {
		return porcentaje;
	}

	public void setPorcentaje(Double porcentaje) {
		this.porcentaje = porcentaje;
	}

	public String getTipoPractica() {
		return tipoPractica;
	}

	public void setTipoPractica(String tipoPractica) {
		this.tipoPractica = tipoPractica;
	}
}
