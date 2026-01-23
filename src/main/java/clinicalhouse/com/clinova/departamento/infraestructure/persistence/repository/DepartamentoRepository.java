package clinicalhouse.com.clinova.departamento.infraestructure.persistence.repository;

import clinicalhouse.com.clinova.departamento.infraestructure.persistence.entity.DepartamentoEntidad;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DepartamentoRepository extends JpaRepository<DepartamentoEntidad, Long> {
    List<DepartamentoEntidad> findByPaisId(Long paisId);
    Boolean existsByNombre(String nombre);
}
