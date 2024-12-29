package com.ug.ec.interfaces;

import com.ug.ec.dto.DetalleCatalogoDto;

import java.util.List;

public interface IDetalleCatalogo {
    List<DetalleCatalogoDto> getAll();
    DetalleCatalogoDto getById(Long id);
    DetalleCatalogoDto create(DetalleCatalogoDto detalleCatalogoDto);
    DetalleCatalogoDto update(Long id, DetalleCatalogoDto detalleCatalogoDto);
    void delete(Long id);
}
