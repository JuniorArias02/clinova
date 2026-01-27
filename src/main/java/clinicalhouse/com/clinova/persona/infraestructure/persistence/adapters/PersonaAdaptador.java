package clinicalhouse.com.clinova.persona.infraestructure.persistence.adapters;

import clinicalhouse.com.clinova.ciudad.infraestructure.persistence.repository.CiudadRepository;
import clinicalhouse.com.clinova.departamento.infraestructure.persistence.repository.DepartamentoRepository;
import clinicalhouse.com.clinova.pais.infraestructure.persistence.repository.PaisRepository;
import clinicalhouse.com.clinova.persona.application.dtos.PersonaDTO;
import clinicalhouse.com.clinova.persona.application.dtos.PersonaResponseDTO;
import clinicalhouse.com.clinova.persona.application.ports.PersonaPuerto;
import clinicalhouse.com.clinova.persona.domain.exceptions.*;
import clinicalhouse.com.clinova.persona.domain.mappers.PersonaMapper;
import clinicalhouse.com.clinova.persona.domain.model.Persona;
import clinicalhouse.com.clinova.persona.infraestructure.persistence.entity.PersonaEntidad;
import clinicalhouse.com.clinova.persona.infraestructure.persistence.repository.PersonaRepository;
import clinicalhouse.com.clinova.tipodocumento.domain.exceptions.TipoDocumentoNotFoundException;
import clinicalhouse.com.clinova.tipodocumento.infraestructure.persistence.repository.TipoDocumentoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;

@RequiredArgsConstructor
@Service
public class PersonaAdaptador implements PersonaPuerto {

    private final PersonaRepository personaRepository;
    private final TipoDocumentoRepository tipoDocumentoRepository;
    private final PaisRepository paisRepository;
    private final DepartamentoRepository departamentoRepository;
    private final CiudadRepository ciudadRepository;

    @Override
    @Transactional
    public PersonaResponseDTO crearPersona(PersonaDTO personaDTO) {
        validarCreacion(personaDTO);
        PersonaEntidad personaEntidad = PersonaMapper.personaDTOToPersonaEntidad(personaDTO);
        personaEntidad.setFechaCreacion(new Date());
        personaEntidad.setCreadoPor("SYSTEM");
        personaEntidad.setTipoDocumento(tipoDocumentoRepository.findById(personaDTO.tipoDocumentoId()).orElseThrow(TipoDocumentoNotFoundException::new));
        personaEntidad.setPaisNacimiento(paisRepository.getReferenceById(personaDTO.paisNacimientoId()));
        personaEntidad.setDepartamentoNacimiento(departamentoRepository.getReferenceById(personaDTO.departamentoNacimientoId()));
        personaEntidad.setCiudadNacimiento(ciudadRepository.getReferenceById(personaDTO.ciudadNacimientoId()));
        personaEntidad.setPaisResidencia(paisRepository.getReferenceById(personaDTO.paisResidenciaId()));
        personaEntidad.setDepartamentoResidencia(departamentoRepository.getReferenceById(personaDTO.departamentoResidenciaId()));
        personaEntidad.setCiudadResidencia(ciudadRepository.getReferenceById(personaDTO.ciudadResidenciaId()));
        PersonaEntidad entidadGuardada = personaRepository.save(personaEntidad);
        return PersonaMapper.personaEntidadToResponseDTO(entidadGuardada);
    }

    @Override
    public Persona obtenerPersonaPorId(Long id) {
        return personaRepository.findById(id)
                .map(PersonaMapper::personaEntidadtoPersona)
                .orElse(null);
    }

    @Override
    public Persona obtenerPersonaPorDocumento(String documento) {
        PersonaEntidad entidad = personaRepository.findByIdentificacion(documento);
        return entidad != null ? PersonaMapper.personaEntidadtoPersona(entidad) : null;
    }

    @Override
    public Persona obtenerPersonas() {
        return null;
    }

    @Override
    @Transactional
    public Persona actualizarPersonaPorId(Long id, PersonaDTO personaDTO) {
        return personaRepository.findById(id).map(entidad -> {
            entidad.setPrimerNombre(personaDTO.primerNombre());
            entidad.setPrimerApellido(personaDTO.primerApellido());

            entidad.setCiudadResidencia(ciudadRepository.getReferenceById(personaDTO.ciudadResidenciaId()));

            entidad.setFechaModificacion(new Date());
            return PersonaMapper.personaEntidadtoPersona(personaRepository.save(entidad));
        }).orElse(null);
    }

    @Override
    @Transactional
    public Void eliminarPersonaPorId(Long id) {
        personaRepository.deleteById(id);
        return null;
    }

    public void validarCreacion(PersonaDTO personaDTO) {
        if(personaDTO.ciudadResidenciaId() == null){
            throw new PersonaCiudadResidenciaNullException();
        }
        if(personaDTO.departamentoResidenciaId() == null){
            throw new PersonaDepartamentoResidenciaNullException();
        }
        if(personaDTO.paisNacimientoId() == null){
            throw new PersonaPaisNacimientoNullException();
        }
        if(personaDTO.paisResidenciaId() == null){
            throw new PersonaPaisResidenciaNullException();
        }
        if(personaDTO.ciudadNacimientoId() == null){
            throw new PersonaCiudadNacimientoNullException();
        }
        if(personaDTO.departamentoNacimientoId() == null){
            throw new PersonaDepartamentoNacimientoNullException();
        }
        if(personaDTO.primerNombre() == null || personaDTO.primerNombre().isEmpty()){
            throw new PersonaPrimerNombreNullException();
        }
        if(personaDTO.primerApellido() == null || personaDTO.primerApellido().isEmpty()){
            throw new PersonaPrimerApellidoNullException();
        }
        if(personaDTO.correoElectronico() == null || personaDTO.correoElectronico().isEmpty()){
            throw new PersonaCorreoElectronicoNullException();
        }
        if(personaRepository.existsByCorreoElectronico(personaDTO.correoElectronico())){
            throw new PersonaCorreoElectronicoAlreadyExistsException();
        }
        if(personaRepository.existsByIdentificacion(personaDTO.identificacion())){
            throw new PersonaAlreadyExistsException();
        }
        if(personaDTO.direccionResidencia() == null || personaDTO.direccionResidencia().isEmpty()){
            throw new PersonaDireccionResidenciaNullException();
        }
        if(personaDTO.fechaNacimiento() == null){
            throw new PersonaFechaNacimientoNullException();
        }
    }
}