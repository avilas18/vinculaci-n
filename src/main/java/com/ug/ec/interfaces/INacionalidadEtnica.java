package com.ug.ec.interfaces;

import com.ug.ec.dto.NacionalidadEtnicaDto;

import java.util.List;

public interface INacionalidadEtnica {
    List<NacionalidadEtnicaDto> getAll();
    NacionalidadEtnicaDto getById(Long id);
    NacionalidadEtnicaDto create(NacionalidadEtnicaDto nacionalidadEtnicaDto);
    NacionalidadEtnicaDto update(Long id, NacionalidadEtnicaDto nacionalidadEtnicaDto);
    void delete(Long id);
}
