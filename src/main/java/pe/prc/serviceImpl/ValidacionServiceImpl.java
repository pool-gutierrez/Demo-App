package pe.prc.serviceImpl;

import java.util.Collection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import pe.prc.entity.PalabraEntity;
import pe.prc.entity.ValidacionEntity;
import pe.prc.repository.ValidacionRepository;
import pe.prc.service.ValidacionService;

@Service
public class ValidacionServiceImpl implements ValidacionService {
	
	@Autowired
	private ValidacionRepository repository;
	
	@Override
	@Transactional
	public Collection<ValidacionEntity> findAll() {
		return repository.findAll();
	}
	
	@Override
	@Transactional
	public ValidacionEntity findByPalabra(PalabraEntity palabraEntity) {
		return repository.findByPalabra(palabraEntity);
	}
	
	@Override
	@Transactional(readOnly = false)
	public void insert(ValidacionEntity validacionEntity) {
		repository.save(validacionEntity);
	}
	
	@Override
	@Transactional(readOnly = false)
	public void deleteAll() {
		repository.deleteAll();
	}
}
