package pe.prc.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import pe.prc.entity.PalabraEntity;
import pe.prc.entity.ValidacionEntity;

public interface ValidacionRepository extends JpaRepository<ValidacionEntity, Integer> {

	public ValidacionEntity findByPalabra(PalabraEntity palabraEntity);
}
