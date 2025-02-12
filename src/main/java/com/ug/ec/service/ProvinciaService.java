package com.ug.ec.service;

import com.ug.ec.config.ApiUrlsConfig;
import com.ug.ec.dao.ProvinciaDao;
import com.ug.ec.domain.Provincia;
import com.ug.ec.dto.provincia.ProvinciaDto;
import com.ug.ec.dto.provincia.ProvinciaNameDto;
import com.ug.ec.exception.CustomRuntimeException;
import com.ug.ec.interfaces.IProvincia;
import com.ug.ec.mapper.ProvinciaMapper;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;
import java.util.List;
import java.util.Optional;

@Service
public class ProvinciaService implements IProvincia {

    @Autowired
    private ProvinciaDao provinciaDao;

    @Autowired
    private ProvinciaMapper provinciaMapper;

    @Autowired
    private RestTemplate restTemplate;  // Inyectar RestTemplate

    @Override
    public List<ProvinciaDto> getAll() {
        try {
            // Primero intentamos obtener las provincias desde la base de datos
            List<Provincia> provincias = provinciaDao.findAll();
            if (provincias.isEmpty()) {
                // Si no hay provincias en la base de datos, las obtenemos desde la API externa
                return getProvinciasFromApi();
            }
            return provinciaMapper.toDtos(provincias);
        } catch (RuntimeException e) {
            throw new CustomRuntimeException(
                    e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "500"
            );
        }
    }

    private List<ProvinciaDto> getProvinciasFromApi() {
        try {
            // Usamos la URL estática de la clase ApiUrlsConfig
            String url = ApiUrlsConfig.API_PROVINCIAS_URL;  // Accedemos a la URL de provincias
            return restTemplate.getForObject(url, List.class);
        } catch (Exception e) {
            throw new CustomRuntimeException(
                    "Error al obtener las provincias desde la API externa",
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "500"
            );
        }
    }

    @Override
    public ProvinciaNameDto getById(Long id) {
        Provincia provincia = provinciaDao.findById(id)
                .orElseThrow(() -> new CustomRuntimeException(
                        "Registro no encontrado",
                        HttpStatus.NOT_FOUND,
                        "404"
                ));

        return provinciaMapper.toSearchDto(provincia);
    }

    @Override
    @Transactional
    public ProvinciaDto create(ProvinciaDto dto) {
        try {
            Provincia provincia = provinciaMapper.toEntity(dto);
            Provincia savedProvincia = provinciaDao.save(provincia);
            return provinciaMapper.toDto(savedProvincia);
        } catch (RuntimeException e) {
            throw new CustomRuntimeException(
                    e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "500"
            );
        }
    }

    @Override
    @Transactional
    public ProvinciaDto update(ProvinciaDto dto) {
        Provincia provinciaSearch = provinciaDao.findById(dto.getId())
                .orElseThrow(() -> new CustomRuntimeException(
                        "Registro no encontrado",
                        HttpStatus.NOT_FOUND,
                        "404"
                ));

        Provincia beforeUpdate = new Provincia();
        BeanUtils.copyProperties(provinciaSearch, beforeUpdate);

        fieldsUpdate(provinciaSearch, dto);

        if (!provinciaSearch.equals(beforeUpdate)) {
            Provincia provinciaUpdate = provinciaDao.save(provinciaSearch);
            return provinciaMapper.toDto(provinciaUpdate);
        }

        return provinciaMapper.toDto(provinciaSearch);
    }

    @Override
    public void fieldsUpdate(Provincia destino, ProvinciaDto origen) {
        Optional.ofNullable(origen.getNombreProvincia()).ifPresent(destino::setNombreProvincia);
        Optional.ofNullable(origen.getEstado()).ifPresent(destino::setEstado);
    }

    @Override
    public void delete(Long id) {
        Provincia provincia = provinciaDao.findById(id)
                .orElseThrow(() -> new CustomRuntimeException(
                        "Registro no encontrado",
                        HttpStatus.NOT_FOUND,
                        "404"
                ));

        provinciaDao.delete(provincia);
    }
}
