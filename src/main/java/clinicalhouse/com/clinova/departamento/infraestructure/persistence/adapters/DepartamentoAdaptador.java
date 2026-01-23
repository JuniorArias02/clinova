package clinicalhouse.com.clinova.departamento.infraestructure.persistence.adapters;

import clinicalhouse.com.clinova.departamento.application.dtos.DepartamentoDTO;
import clinicalhouse.com.clinova.departamento.application.ports.DepartamentoPuerto;
import clinicalhouse.com.clinova.departamento.domain.exceptions.DepartamentoNombreAlreadyExistsException;
import clinicalhouse.com.clinova.departamento.domain.exceptions.DepartamentoNombreNullException;
import clinicalhouse.com.clinova.departamento.domain.exceptions.DepartamentoNotFoundException;
import clinicalhouse.com.clinova.departamento.domain.model.Departamento;
import clinicalhouse.com.clinova.departamento.infraestructure.mappers.DepartamentoMapper;
import clinicalhouse.com.clinova.departamento.infraestructure.persistence.entity.DepartamentoEntidad;
import clinicalhouse.com.clinova.departamento.infraestructure.persistence.repository.DepartamentoRepository;
import clinicalhouse.com.clinova.pais.application.ports.PaisPuerto;
import clinicalhouse.com.clinova.pais.domain.exceptions.PaisNullException;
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
public class DepartamentoAdaptador implements DepartamentoPuerto {
    private final DepartamentoRepository departamentoRepository;
    private final PaisPuerto paisPuerto;
    private final EntityManager entityManager;

    @Override
    @Transactional
    public Departamento crearDepartamento(DepartamentoDTO departamentoDTO) {
        validarCreacion(departamentoDTO);
        paisPuerto.obtenerPaisPorId(departamentoDTO.paisId());
        PaisEntidad paisEntidad = entityManager.getReference(PaisEntidad.class, departamentoDTO.paisId());
        DepartamentoEntidad departamentoEntidad = new DepartamentoEntidad();
        departamentoEntidad.setNombre(departamentoDTO.nombre());
        departamentoEntidad.setPais(paisEntidad);
        departamentoEntidad.setFechaCreacion(LocalDateTime.now(ZoneId.of("America/Bogota")));
        departamentoEntidad.setCreadoPor("pues por mi");
        departamentoEntidad.setModificadoPor("pues por mi");
        departamentoRepository.save(departamentoEntidad);
        return new Departamento(departamentoEntidad);
    }

    @Override
    public Departamento obtenerDepartamentoPorId(Long id) {
        return DepartamentoMapper.toDepartamento(departamentoRepository.findById(id).orElseThrow(DepartamentoNotFoundException::new));
    }

    @Override
    public List<Departamento> obtenerDepartamentoPorPaisId(Long paisId) {
        return  departamentoRepository.findByPaisId(paisId).stream().map(DepartamentoMapper::toDepartamento).toList();
    }

    @Override
    public List<Departamento> obtenerDepartamentos() {
        return  departamentoRepository.findAll().stream().map(DepartamentoMapper::toDepartamento).toList();
    }

    @Override
    public Departamento actualizarDepartamentoPorId(Long id, DepartamentoDTO departamentoDTO) {
        return departamentoRepository.findById(id).map(departamentoEntidad -> {
            if(departamentoDTO.nombre() != null){
                departamentoEntidad.setNombre(departamentoDTO.nombre());
            }
            if(departamentoDTO.paisId() != null){
                paisPuerto.obtenerPaisPorId(departamentoDTO.paisId());
                PaisEntidad paisEntidad = entityManager.getReference(PaisEntidad.class, departamentoDTO.paisId());
                departamentoEntidad.setPais(paisEntidad);
            }
            departamentoEntidad.setFechaModificacion(LocalDateTime.now(ZoneId.of("America/Bogota")));
            departamentoEntidad.setModificadoPor("pues por mi");
            departamentoRepository.save(departamentoEntidad);
            return DepartamentoMapper.toDepartamento(departamentoEntidad);
        }).orElseThrow(DepartamentoNotFoundException::new);
    }

    @Override
    public Void eliminarDepartamentoPorId(Long id) {
        departamentoRepository.findById(id).orElseThrow(DepartamentoNotFoundException::new);
        departamentoRepository.deleteById(id);
        return null;
    }

    public void validarCreacion(DepartamentoDTO departamentoDTO){
        if(existsByNombre(departamentoDTO.nombre())){
            throw new DepartamentoNombreAlreadyExistsException();
        }
        if(departamentoDTO.nombre().isBlank() && departamentoDTO.nombre().isEmpty()){
            throw new DepartamentoNombreNullException();
        }

        if(departamentoDTO.paisId() == null){
            throw new PaisNullException();
        }
    }

    public boolean existsByNombre(String nombre){
        return departamentoRepository.existsByNombre(nombre);
    }


}
