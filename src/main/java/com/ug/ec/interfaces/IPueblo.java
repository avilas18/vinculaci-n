package com.ug.ec.interfaces;

import com.ug.ec.domain.Pueblo;
import com.ug.ec.dto.pueblo.PuebloDto;

import java.util.List;

public interface IPueblo {
    List<PuebloDto> getAll();
    PuebloDto getById(Long id);
    PuebloDto create(PuebloDto dto);
    PuebloDto update(PuebloDto dto);
    void fieldsUpdate(Pueblo destino, PuebloDto origen);
    void delete(Long id);
}
