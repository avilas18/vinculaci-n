package com.ug.ec.interfaces;

import com.ug.ec.domain.DetalleCatalogo;
import com.ug.ec.dto.detalle_catalogo.DetalleCatalogoCreateDto;
import com.ug.ec.dto.detalle_catalogo.DetalleCatalogoDto;
import com.ug.ec.dto.detalle_catalogo.DetalleCatalogoSearchDto;
import com.ug.ec.dto.detalle_catalogo.DetalleCatalogoUpdateDto;

import java.util.List;

public interface IDetalleCatalogo {
    List<DetalleCatalogoDto> getAll();
    DetalleCatalogoSearchDto getById(Long id);
    DetalleCatalogoDto create(DetalleCatalogoCreateDto dto);
    DetalleCatalogoDto update(DetalleCatalogoUpdateDto dto);
    void fieldsUpdate(DetalleCatalogo destino, DetalleCatalogoUpdateDto origen);
    void delete(Long id);
}
