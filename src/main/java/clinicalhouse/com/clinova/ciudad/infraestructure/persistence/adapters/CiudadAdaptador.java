package clinicalhouse.com.clinova.ciudad.infraestructure.persistence.adapters;

import clinicalhouse.com.clinova.ciudad.application.dtos.CiudadDTO;
import clinicalhouse.com.clinova.ciudad.application.ports.CiudadPuerto;
import clinicalhouse.com.clinova.ciudad.domain.exceptions.CiudadNombreAlreadyExistsException;
import clinicalhouse.com.clinova.ciudad.domain.exceptions.CiudadNombreNullException;
import clinicalhouse.com.clinova.ciudad.domain.exceptions.CiudadNotFoundException;
import clinicalhouse.com.clinova.ciudad.domain.model.Ciudad;
import clinicalhouse.com.clinova.ciudad.infraestructure.mappers.CiudadMapper;
import clinicalhouse.com.clinova.ciudad.infraestructure.persistence.entity.CiudadEntidad;
import clinicalhouse.com.clinova.ciudad.infraestructure.persistence.repository.CiudadRepository;
import clinicalhouse.com.clinova.departamento.application.ports.DepartamentoPuerto;
import clinicalhouse.com.clinova.departamento.domain.exceptions.DepartamentoNullException;
import clinicalhouse.com.clinova.departamento.domain.model.Departamento;
import clinicalhouse.com.clinova.departamento.infraestructure.persistence.entity.DepartamentoEntidad;
import clinicalhouse.com.clinova.pais.infraestructure.persistence.entity.PaisEntidad;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;
@RequiredArgsConstructor
@Service
public class CiudadAdaptador implements CiudadPuerto {
    private final CiudadRepository ciudadRepository;
    private final DepartamentoPuerto departamentoPuerto;
    private final EntityManager entityManager;

    @Override
    @Transactional
    public Ciudad crearCiudad(CiudadDTO ciudadDTO) {
        validarCreacion(ciudadDTO);
        departamentoPuerto.obtenerDepartamentoPorId(ciudadDTO.departamentoId());
        DepartamentoEntidad departamentoEntidad = entityManager.getReference(DepartamentoEntidad.class, ciudadDTO.departamentoId());
        CiudadEntidad ciudadEntidad = new CiudadEntidad();
        ciudadEntidad.setNombre(ciudadDTO.nombre());
        ciudadEntidad.setDepartamento(departamentoEntidad);
        ciudadEntidad.setFechaCreacion(LocalDateTime.now(ZoneId.of("America/Bogota")));
        ciudadEntidad.setCreadoPor("pues por mi");
        ciudadEntidad.setModificadoPor("pues por mi");
        ciudadRepository.save(ciudadEntidad);
        return new Ciudad(ciudadEntidad);
    }

    @Override
    public Ciudad obtenerCiudadPorId(Long id) {
        return CiudadMapper.toCiudad(ciudadRepository.findById(id).orElseThrow(CiudadNotFoundException::new));
    }

    @Override
    public List<Ciudad> obtenerCiudadPorDepartamentoId(Long departamentoId) {
        return  ciudadRepository.findByDepartamentoId(departamentoId).stream().map(CiudadMapper::toCiudad).toList();
    }

    @Override
    public List<Ciudad> obtenerCiudades() {
        return  ciudadRepository.findAll().stream().map(CiudadMapper::toCiudad).toList();
    }

    @Override
    public Ciudad actualizarCiudadPorId(Long id, CiudadDTO ciudadDTO) {
        return ciudadRepository.findById(id).map(ciudadEntidad -> {
            if(ciudadDTO.nombre() != null){
                ciudadEntidad.setNombre(ciudadDTO.nombre());
            }
            if(ciudadDTO.departamentoId() != null){
                departamentoPuerto.obtenerDepartamentoPorId(ciudadDTO.departamentoId());
                DepartamentoEntidad departamentoEntidad = entityManager.getReference(DepartamentoEntidad.class, ciudadDTO.departamentoId());
                ciudadEntidad.setDepartamento(departamentoEntidad);
            }
            ciudadEntidad.setFechaModificacion(LocalDateTime.now(ZoneId.of("America/Bogota")));
            ciudadEntidad.setModificadoPor("pues por mi");
            ciudadRepository.save(ciudadEntidad);
            return CiudadMapper.toCiudad(ciudadEntidad);
        }).orElseThrow(CiudadNotFoundException::new);
    }

    @Override
    public Void eliminarCiudadPorId(Long id) {
        ciudadRepository.findById(id).orElseThrow(CiudadNotFoundException::new);
        ciudadRepository.deleteById(id);
        return null;
    }

    public void validarCreacion(CiudadDTO ciudadDTO){
        if(existsByNombre(ciudadDTO.nombre())){
            throw new CiudadNombreAlreadyExistsException();
        }
        if(ciudadDTO.nombre().isBlank() && ciudadDTO.nombre().isEmpty()){
            throw new CiudadNombreNullException();
        }

        if(ciudadDTO.departamentoId() == null){
            throw new DepartamentoNullException();
        }
    }

    public boolean existsByNombre(String nombre){
        return ciudadRepository.existsByNombre(nombre);
    }


}
