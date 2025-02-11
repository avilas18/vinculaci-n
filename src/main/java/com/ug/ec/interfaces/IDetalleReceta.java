package com.ug.ec.interfaces;

import com.ug.ec.domain.DetalleReceta;
import com.ug.ec.dto.detalle_receta.DetalleRecetaCreateDto;
import com.ug.ec.dto.detalle_receta.DetalleRecetaDto;
import com.ug.ec.dto.detalle_receta.DetalleRecetaSearchDto;
import com.ug.ec.dto.detalle_receta.DetalleRecetaUpdateDto;

import java.util.List;

public interface IDetalleReceta {
    List<DetalleRecetaDto> getAll();
    DetalleRecetaSearchDto getById(Long id);
    DetalleRecetaDto create(DetalleRecetaCreateDto dto);
    DetalleRecetaDto update(DetalleRecetaUpdateDto dto);
    void fieldsUpdate(DetalleReceta destino, DetalleRecetaUpdateDto origen);
    void delete(Long id);
}
