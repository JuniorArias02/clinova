package clinicalhouse.com.clinova.ciudad.infraestructure.persistence.repository;

import clinicalhouse.com.clinova.ciudad.infraestructure.persistence.entity.CiudadEntidad;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CiudadRepository extends JpaRepository<CiudadEntidad, Long> {
    List<CiudadEntidad> findByDepartamentoId(Long departamentoId);
    Boolean existsByNombre(String nombre);
}
