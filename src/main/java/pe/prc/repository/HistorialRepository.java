package pe.prc.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import pe.prc.entity.HistorialEntity;

public interface HistorialRepository extends JpaRepository<HistorialEntity, Integer> {

	public List<HistorialEntity> findByTipoPractica(String tipoPractica);
}
