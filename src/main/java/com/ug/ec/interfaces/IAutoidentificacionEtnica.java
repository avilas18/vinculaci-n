package com.ug.ec.interfaces;

import com.ug.ec.domain.AutoidentificacionEtnica;
import com.ug.ec.dto.autoidentificacion_etnica.IdentidadEtnicaCreateDto;
import com.ug.ec.dto.autoidentificacion_etnica.IdentidadEtnicaDto;
import com.ug.ec.dto.autoidentificacion_etnica.IdentidadEtnicaSearchDto;
import com.ug.ec.dto.autoidentificacion_etnica.IdentidadEtnicaUpdateDto;

import java.util.List;

public interface IAutoidentificacionEtnica {
    List<IdentidadEtnicaDto> getAll();
    IdentidadEtnicaSearchDto getById(Long id);
    IdentidadEtnicaDto create(IdentidadEtnicaCreateDto dto);
    IdentidadEtnicaDto update(IdentidadEtnicaUpdateDto dto);
    void fieldsUpdate(AutoidentificacionEtnica destino, IdentidadEtnicaUpdateDto origen);
    void delete(Long id);
}
