package com.ug.ec.service;

import com.ug.ec.dao.DetalleRecetaDao;
import com.ug.ec.dao.MedicamentoDao;
import com.ug.ec.dao.RecetaDao;
import com.ug.ec.domain.DetalleReceta;
import com.ug.ec.domain.Medicamento;
import com.ug.ec.domain.Receta;
import com.ug.ec.dto.detalle_receta.DetalleRecetaCreateDto;
import com.ug.ec.dto.detalle_receta.DetalleRecetaDto;
import com.ug.ec.dto.detalle_receta.DetalleRecetaSearchDto;
import com.ug.ec.dto.detalle_receta.DetalleRecetaUpdateDto;
import com.ug.ec.exception.CustomRuntimeException;
import com.ug.ec.interfaces.IDetalleReceta;
import com.ug.ec.mapper.DetalleRecetaMapper;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;

@Service
public class DetalleRecetaService implements IDetalleReceta {
    @Autowired
    private DetalleRecetaDao detalleRecetaDao;

    @Autowired
    private RecetaDao recetaDao;

    @Autowired
    private MedicamentoDao medicamentoDao;

    @Autowired
    private DetalleRecetaMapper detalleRecetaMapper;

    @Override
    public List<DetalleRecetaDto> getAll() {
        try {
            List<DetalleReceta> detalleRecetas = detalleRecetaDao.findAll();

            return detalleRecetaMapper.toDtos(detalleRecetas);

        } catch (RuntimeException e) {
            throw new CustomRuntimeException(
                    e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "500"
            );
        }
    }

    @Override
    public DetalleRecetaSearchDto getById(Long id) {
        DetalleReceta detalleReceta = detalleRecetaDao.findById(id)
                .orElseThrow(() ->
                   new CustomRuntimeException(
                           "Registro no encontrado",
                           HttpStatus.NOT_FOUND,
                           "404"
                   )
                );

        return detalleRecetaMapper.toSearchDto(detalleReceta);
    }

    @Override
    @Transactional
    public DetalleRecetaDto create(DetalleRecetaCreateDto dto) {
        Receta receta = recetaDao.findById(dto.getReceta())
                .orElseThrow(() ->
                        new CustomRuntimeException(
                                "La receta ingresada no existe",
                                HttpStatus.NOT_FOUND,
                                "404"
                        )
                );

        List<Medicamento> medicamentosEncontrados = medicamentoDao.findAllById(dto.getMedicamentos());

        if(medicamentosEncontrados.size() != dto.getMedicamentos().size()) {
            throw new CustomRuntimeException(
                    "Uno o más medicamentos no existen",
                    HttpStatus.NOT_FOUND,
                    "404"
            );
        }

        DetalleReceta detalleReceta = detalleRecetaMapper.toEntity(dto);
        detalleReceta.setReceta(receta);
        detalleReceta.setMedicamentos(new HashSet<>(medicamentosEncontrados));

        DetalleReceta newDetalleReceta = detalleRecetaDao.save(detalleReceta);

        return detalleRecetaMapper.toDto(newDetalleReceta);
    }

    @Override
    @Transactional
    public DetalleRecetaDto update(DetalleRecetaUpdateDto dto) {
        DetalleReceta detalleRecetaSearch = detalleRecetaDao.findById(dto.getId())
                .orElseThrow(
                        () -> new CustomRuntimeException(
                                "Registro no encontrado",
                                HttpStatus.NOT_FOUND,
                                "404"
                        )
                );

        DetalleReceta beforeUpdate = new DetalleReceta();
        BeanUtils.copyProperties(detalleRecetaSearch, beforeUpdate);

        fieldsUpdate(detalleRecetaSearch, dto);

        if(!detalleRecetaSearch.equals(beforeUpdate)) {
            DetalleReceta detalleRecetaUpdate = detalleRecetaDao.save(detalleRecetaSearch);
            return detalleRecetaMapper.toDto(detalleRecetaUpdate);
        }

        return detalleRecetaMapper.toDto(detalleRecetaSearch);
    }

    @Override
    public void fieldsUpdate(DetalleReceta destino, DetalleRecetaUpdateDto origen) {
        Optional.ofNullable(origen.getNombreMedicamento()).ifPresent(destino::setNombreMedicamento);
        Optional.ofNullable(origen.getInstrucciones()).ifPresent(destino::setInstrucciones);
        Optional.ofNullable(origen.getDosis()).ifPresent(destino::setDosis);
        Optional.ofNullable(origen.getFrecuencia()).ifPresent(destino::setFrecuencia);
        Optional.ofNullable(origen.getDuracion()).ifPresent(destino::setDuracion);

        Optional.ofNullable(origen.getReceta()).ifPresent(id ->
                destino.setReceta(
                        recetaDao.findById(id).orElseThrow(() -> new CustomRuntimeException(
                                        "La receta ingresada no existe",
                                        HttpStatus.NOT_FOUND,
                                        "404"
                                )
                        )
                )
        );

        Optional.ofNullable(origen.getMedicamentos()).ifPresent(ids -> {
            destino.setMedicamentos(new HashSet<>(medicamentoDao.findAllById(ids)));
        });
    }

    @Override
    public void delete(Long id) {
        DetalleReceta detalleReceta = detalleRecetaDao.findById(id)
                .orElseThrow(
                        () -> new CustomRuntimeException(
                                "Registro no encontrado",
                                HttpStatus.NOT_FOUND,
                                "404"
                        )
                );

        detalleRecetaDao.delete(detalleReceta);
    }
}
