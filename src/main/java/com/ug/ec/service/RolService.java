package com.ug.ec.service;

import com.ug.ec.dao.RolDao;
import com.ug.ec.domain.Rol;
import com.ug.ec.dto.RolDto;
import com.ug.ec.interfaces.IRol;
import com.ug.ec.mapper.RolMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RolService implements IRol {
    @Autowired
    private RolDao rolDao;

    @Autowired
    private RolMapper rolMapper;

    @Override
    public List<RolDto> getAll() {
        List<Rol> roles = rolDao.findAll();
        return rolMapper.toRolesDtos(roles);
    }

    @Override
    public RolDto getById(Long id) {
        Rol rol = rolDao.findById(id)
                .orElseThrow(() -> new RuntimeException("Id del rol no encontrado"));
        return rolMapper.toRolDto(rol);
    }

    @Override
    public RolDto create(RolDto rolDto) {
        Rol rol = rolMapper.toRol(rolDto);
        Rol newRol = rolDao.save(rol);
        return rolMapper.toRolDto(newRol);
    }

    @Override
    public RolDto update(Long id, RolDto rolDto) {
        Rol rol = rolDao.findById(id)
                .orElseThrow(() -> new RuntimeException("Id del rol no encontrado"));

        rol.setName(rolDto.getNombreRol());
//        rol.set(rolDto.getDescripcion());

        Rol updatedRol = rolDao.save(rol);

        return rolMapper.toRolDto(updatedRol);
    }

    @Override
    public void delete(Long id) {
        if (rolDao.existsById(id)) {
            rolDao.deleteById(id);
        } else {
            throw new RuntimeException("Id del rol no encontrado");
        }
    }
}
