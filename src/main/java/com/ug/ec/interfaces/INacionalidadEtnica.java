package com.ug.ec.interfaces;

import com.ug.ec.domain.NacionalidadEtnica;
import com.ug.ec.dto.nacionalidad_etnica.NacionalidadEtnicaCreateDto;
import com.ug.ec.dto.nacionalidad_etnica.NacionalidadEtnicaDto;
import com.ug.ec.dto.nacionalidad_etnica.NacionalidadEtnicaSearchDto;
import com.ug.ec.dto.nacionalidad_etnica.NacionalidadEtnicaUpdateDto;

import java.util.List;

public interface INacionalidadEtnica {
    List<NacionalidadEtnicaDto> getAll();
    NacionalidadEtnicaSearchDto getById(Long id);
    NacionalidadEtnicaDto create(NacionalidadEtnicaCreateDto dto);
    NacionalidadEtnicaDto update(NacionalidadEtnicaUpdateDto dto);
    void fieldsUpdate(NacionalidadEtnica destino, NacionalidadEtnicaUpdateDto origen);
    void delete(Long id);
}
