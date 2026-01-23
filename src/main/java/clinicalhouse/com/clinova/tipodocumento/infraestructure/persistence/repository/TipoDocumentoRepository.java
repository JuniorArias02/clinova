package clinicalhouse.com.clinova.tipodocumento.infraestructure.persistence.repository;

import clinicalhouse.com.clinova.tipodocumento.infraestructure.persistence.entity.TipoDocumentoEntidad;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TipoDocumentoRepository extends JpaRepository<TipoDocumentoEntidad, Long> {
    List<TipoDocumentoEntidad> findByPaisId(Long paisId);
    Boolean existsBySigla(String sigla);
    Boolean existsByNombre(String nombre);
}
