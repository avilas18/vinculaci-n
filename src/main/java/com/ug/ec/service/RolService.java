package com.ug.ec.service;

import com.ug.ec.dao.PermisoDao;
import com.ug.ec.dao.RolDao;
import com.ug.ec.domain.Permiso;
import com.ug.ec.domain.Rol;
import com.ug.ec.dto.rol.RolDto;
import com.ug.ec.interfaces.IRol;
import com.ug.ec.mapper.RolMapper;
import com.ug.ec.config.ApiUrlsConfig;  // Importar la clase de configuración
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class RolService implements IRol {
    @Autowired
    private RolDao rolDao;
    @Autowired
    private PermisoDao permisoDao;

    @Autowired
    private RolMapper rolMapper;

    @Autowired
    private RestTemplate restTemplate;  // Inyección de RestTemplate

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
        Set<Permiso> permisos = new HashSet<>();

        rolDto.getPermisos().forEach(
                permiso -> permisos.add(permisoDao.findById(permiso.getId()).orElse(null))
        );

        Rol rol = rolMapper.toRol(rolDto);
        rol.setPermisos(permisos);
        Rol rolNew = rolDao.save(rol);

        return rolMapper.toRolDto(rolNew);
    }

    @Override
    public RolDto update(RolDto rolDto) {
        Set<Permiso> permisos = new HashSet<>();

        boolean isPresent = rolDao.findById(rolDto.getId()).isPresent();

        if (!isPresent) return null;

        rolDto.getPermisos().forEach(
                permiso -> permisos.add(permisoDao.findById(permiso.getId()).orElse(null))
        );

        Rol rol = rolMapper.toRol(rolDto);
        rol.setPermisos(permisos);

        Rol rolUpdate = rolDao.save(rol);

        return rolMapper.toRolDto(rolUpdate);
    }

    @Override
    public void delete(Long id) {
        if (rolDao.existsById(id)) {
            rolDao.deleteById(id);
        } else {
            throw new RuntimeException("Id del rol no encontrado");
        }
    }

    // Nuevo método para obtener los roles desde una API externa
    public List<RolDto> getRolesFromApi() {
        try {
            String url = ApiUrlsConfig.API_ROLES_URL;  // Acceder a la URL desde la configuración
            return restTemplate.getForObject(url, List.class);
        } catch (Exception e) {
            throw new RuntimeException(
                    "Error al obtener los roles desde la API externa",
                    e
            );
        }
    }
}
