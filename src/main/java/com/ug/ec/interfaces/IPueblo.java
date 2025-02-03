package com.ug.ec.interfaces;

import com.ug.ec.dto.PuebloDto;

import java.util.List;

public interface IPueblo {
    List<PuebloDto> getAll();
    PuebloDto getById(Long id);
    PuebloDto create(PuebloDto puebloDto);
    PuebloDto update(Long id, PuebloDto puebloDto);
    void delete(Long id);
}
