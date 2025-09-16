package pe.prc.service;

import java.util.Collection;

import pe.prc.entity.PalabraEntity;

public interface PalabraService {

	public Collection<PalabraEntity> findAll();
	public PalabraEntity findById(Integer palabraId);
	public void insert(PalabraEntity palabraEntity);
	public void delete(Integer palabraId);
	public void deleteAll();
}
