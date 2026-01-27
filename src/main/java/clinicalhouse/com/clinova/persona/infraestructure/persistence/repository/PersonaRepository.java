package clinicalhouse.com.clinova.persona.infraestructure.persistence.repository;

import clinicalhouse.com.clinova.persona.infraestructure.persistence.entity.PersonaEntidad;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PersonaRepository extends JpaRepository<PersonaEntidad, Long> {
    PersonaEntidad findByIdentificacion(String identificacion);
    PersonaEntidad findByCorreoElectronico(String correoElectronico);
    boolean existsByCorreoElectronico(String correoElectronico);
    boolean existsByIdentificacion(String identificacion);
}
