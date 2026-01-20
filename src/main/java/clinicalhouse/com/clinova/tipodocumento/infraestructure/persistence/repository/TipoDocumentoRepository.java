package clinicalhouse.com.clinova.tipodocumento.infraestructure.persistence.repository;

import clinicalhouse.com.clinova.tipodocumento.infraestructure.persistence.entity.TipoDocumentoEntidad;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TipoDocumentoRepository extends JpaRepository<TipoDocumentoEntidad, Long> {
}
