package com.ug.ec.interfaces;

import com.ug.ec.dto.DetalleRecetaDto;

import java.util.List;

public interface IDetalleReceta {
    List<DetalleRecetaDto> getAll();
    DetalleRecetaDto getById(Long id);
    DetalleRecetaDto create(DetalleRecetaDto detalleRecetaDto);
    DetalleRecetaDto update(Long id, DetalleRecetaDto detalleRecetaDto);
    void delete(Long id);
}
