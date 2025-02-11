package com.ug.ec.interfaces;

import com.ug.ec.domain.RegistroAdmision;
import com.ug.ec.dto.registro_admision.RegistroAdmisionCreateDto;
import com.ug.ec.dto.registro_admision.RegistroAdmisionDto;
import com.ug.ec.dto.registro_admision.RegistroAdmisionSearchDto;
import com.ug.ec.dto.registro_admision.RegistroAdmisionUpdateDto;

import java.util.List;

public interface IRegistroAdmision {
    List<RegistroAdmisionDto> getAll();
    RegistroAdmisionSearchDto getById(Long id);
    RegistroAdmisionDto create(RegistroAdmisionCreateDto dto);
    RegistroAdmisionDto update(RegistroAdmisionUpdateDto dto);
    void fieldsUpdate(RegistroAdmision destino, RegistroAdmisionUpdateDto origen);
    void delete(Long id);
}
