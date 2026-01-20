package clinicalhouse.com.clinova.pais.infraestructure.persistence.repository;

import clinicalhouse.com.clinova.pais.infraestructure.persistence.entity.PaisEntidad;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaisRepository extends JpaRepository<PaisEntidad,Long> {
}
