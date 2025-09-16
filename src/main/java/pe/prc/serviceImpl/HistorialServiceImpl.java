package pe.prc.serviceImpl;

import java.util.Collection;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import pe.prc.entity.HistorialEntity;
import pe.prc.repository.HistorialRepository;
import pe.prc.service.HistorialService;

@Service
public class HistorialServiceImpl implements HistorialService {

	@Autowired
	private HistorialRepository repository;
	
	@Override
	@Transactional(readOnly = true)
	public Collection<HistorialEntity> findAll() {
		return repository.findAll();
	}
	
	@Override
	@Transactional(readOnly = false)
	public void insert(HistorialEntity historialEntity) {
		repository.save(historialEntity);
	}
	
	@Override
	@Transactional(readOnly = false)
	public void deleteAll() {
		repository.deleteAll();
	}
	
	@Override
	@Transactional(readOnly = true)
	public List<HistorialEntity> findByTipoPractica(String tipoPractica) {
		return repository.findByTipoPractica(tipoPractica);
	}
}
