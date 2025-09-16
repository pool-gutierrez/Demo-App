package pe.prc.serviceImpl;

import java.util.Collection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import pe.prc.entity.PalabraEntity;
import pe.prc.repository.PalabraRepository;
import pe.prc.service.PalabraService;

@Service
public class PalabraServiceImpl implements PalabraService {

	@Autowired
	private PalabraRepository repository;

	@Override
	@Transactional
	public Collection<PalabraEntity> findAll() {
		return repository.findAll();
	}
	
	@Override
	@Transactional
	public PalabraEntity findById(Integer palabraId) {
		return repository.findById(palabraId).orElse(null);
	}

	@Override
	@Transactional(readOnly = false)
	public void insert(PalabraEntity palabraEntity) {
		repository.save(palabraEntity);
	}

	@Override
	@Transactional(readOnly = false)
	public void delete(Integer palabraId) {
		repository.deleteById(palabraId);
	}
	
	@Override
	@Transactional(readOnly = false)
	public void deleteAll() {
		repository.deleteAll();
	}
}
