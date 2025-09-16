package pe.prc.service;

import java.util.Collection;
import java.util.List;

import pe.prc.entity.HistorialEntity;

public interface HistorialService {

	public Collection<HistorialEntity> findAll();
	public void insert(HistorialEntity historialEntity);
	public void deleteAll();
	public List<HistorialEntity> findByTipoPractica(String tipoPractica);
}
