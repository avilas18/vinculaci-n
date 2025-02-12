package com.ug.ec.service;

import com.ug.ec.dao.CatalogoDao;
import com.ug.ec.dao.DetalleCatalogoDao;
import com.ug.ec.dao.PacienteDao;
import com.ug.ec.domain.Catalogo;
import com.ug.ec.domain.DetalleCatalogo;
import com.ug.ec.domain.Paciente;
import com.ug.ec.dto.detalle_catalogo.DetalleCatalogoCreateDto;
import com.ug.ec.dto.detalle_catalogo.DetalleCatalogoDto;
import com.ug.ec.dto.detalle_catalogo.DetalleCatalogoSearchDto;
import com.ug.ec.dto.detalle_catalogo.DetalleCatalogoUpdateDto;
import com.ug.ec.exception.CustomRuntimeException;
import com.ug.ec.interfaces.IDetalleCatalogo;
import com.ug.ec.mapper.DetalleCatalogoMapper;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;

@Service
public class DetalleCatalogoService implements IDetalleCatalogo {
    @Autowired
    private DetalleCatalogoDao detalleCatalogoDao;

    @Autowired
    private CatalogoDao catalogoDao;

    @Autowired
    private PacienteDao pacienteDao;

    @Autowired
    private DetalleCatalogoMapper detalleCatalogoMapper;

    @Override
    public List<DetalleCatalogoDto> getAll() {
        try {
            List<DetalleCatalogo> detalleCatalogos = detalleCatalogoDao.findAll();

            return detalleCatalogoMapper.toDtos(detalleCatalogos);

        } catch (RuntimeException e) {
            throw new CustomRuntimeException(
                    e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "500"
            );
        }
    }

    @Override
    public DetalleCatalogoSearchDto getById(Long id) {
        DetalleCatalogo detalleCatalogo = detalleCatalogoDao.findById(id)
                .orElseThrow(
                        () -> new CustomRuntimeException(
                                "Registro no encontrado",
                                HttpStatus.NOT_FOUND,
                                "404"
                        )
                );

        return detalleCatalogoMapper.toSearchDto(detalleCatalogo);
    }

    @Override
    @Transactional
    public DetalleCatalogoDto create(DetalleCatalogoCreateDto dto) {
        // Buscar el catálogo
        Catalogo catalogo = catalogoDao.findById(dto.getCatalogo())
                .orElseThrow(() -> new CustomRuntimeException(
                        "El catálogo ingresado no existe",
                        HttpStatus.NOT_FOUND,
                        "404"
                ));

        // Buscar todos los pacientes en una sola consulta
        List<Paciente> pacientesEncontrados = pacienteDao.findAllById(dto.getPacientes());

        // Validar si todos los pacientes existen
        if (pacientesEncontrados.size() != dto.getPacientes().size()) {
            throw new CustomRuntimeException(
                    "Uno o más pacientes no existen",
                    HttpStatus.NOT_FOUND,
                    "404"
            );
        }

        // Convertir DTO a entidad
        DetalleCatalogo detalleCatalogo = detalleCatalogoMapper.toEntity(dto);
        detalleCatalogo.setCatalogo(catalogo);
        detalleCatalogo.setPacientes(new HashSet<>(pacientesEncontrados));

        // Guardar en la BD
        DetalleCatalogo newDetalleCatalogo = detalleCatalogoDao.save(detalleCatalogo);

        // Convertir a DTO y devolver
        return detalleCatalogoMapper.toDto(newDetalleCatalogo);
    }

    @Override
    @Transactional
    public DetalleCatalogoDto update(DetalleCatalogoUpdateDto dto) {
        DetalleCatalogo detalleCatalogoSearch = detalleCatalogoDao.findById(dto.getId())
                .orElseThrow(
                        () -> new CustomRuntimeException(
                                "Registro no encontrado",
                                HttpStatus.NOT_FOUND,
                                "404"
                        )
                );

        DetalleCatalogo beforeUpdate = new DetalleCatalogo();
        BeanUtils.copyProperties(detalleCatalogoSearch, beforeUpdate);

        fieldsUpdate(detalleCatalogoSearch, dto);

        if(!detalleCatalogoSearch.equals(beforeUpdate)) {
            DetalleCatalogo detalleCatalogoUpdate = detalleCatalogoDao.save(detalleCatalogoSearch);
            return detalleCatalogoMapper.toDto(detalleCatalogoUpdate);
        }

        return detalleCatalogoMapper.toDto(detalleCatalogoSearch);
    }

    @Override
    public void fieldsUpdate(DetalleCatalogo destino, DetalleCatalogoUpdateDto origen) {
        Optional.ofNullable(origen.getDescripcion()).ifPresent(destino::setDescripcion);
        Optional.ofNullable(origen.getEstado()).ifPresent(destino::setEstado);

        Optional.ofNullable(origen.getCatalogo()).ifPresent(id ->
                destino.setCatalogo(
                        catalogoDao.findById(id).orElseThrow(() -> new CustomRuntimeException(
                                "El catálogo ingresado no existe",
                                HttpStatus.NOT_FOUND,
                                "404"
                                )
                        )
                )
        );

        Optional.ofNullable(origen.getPacientes()).ifPresent(ids -> {
            destino.setPacientes(new HashSet<>(pacienteDao.findAllById(ids)));
        });
    }

    @Override
    public void delete(Long id) {
        DetalleCatalogo detalleCatalogo = detalleCatalogoDao.findById(id)
                .orElseThrow(() -> new CustomRuntimeException(
                        "El catálogo ingresado no existe",
                        HttpStatus.NOT_FOUND,
                        "404"
                        )
                );

        detalleCatalogoDao.delete(detalleCatalogo);
    }
}
