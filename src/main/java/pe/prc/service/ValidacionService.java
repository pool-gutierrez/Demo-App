package pe.prc.service;

import java.util.Collection;

import pe.prc.entity.PalabraEntity;
import pe.prc.entity.ValidacionEntity;

public interface ValidacionService {

	public Collection<ValidacionEntity> findAll();
	public ValidacionEntity findByPalabra(PalabraEntity palabraEntity);
	public void insert(ValidacionEntity validacionEntity);
	public void deleteAll();
}
