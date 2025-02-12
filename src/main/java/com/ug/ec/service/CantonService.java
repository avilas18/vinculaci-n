package com.ug.ec.service;

import com.ug.ec.config.ApiUrlsConfig;  // Importamos la clase ApiUrlsConfig
import com.ug.ec.dao.CantonDao;
import com.ug.ec.dao.ProvinciaDao;
import com.ug.ec.domain.Canton;
import com.ug.ec.domain.Provincia;
import com.ug.ec.dto.canton.CantonCreateDto;
import com.ug.ec.dto.canton.CantonDto;
import com.ug.ec.dto.canton.CantonUpdateDto;
import com.ug.ec.exception.CustomRuntimeException;
import com.ug.ec.interfaces.ICanton;
import com.ug.ec.mapper.CantonMapper;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Optional;

@Service
public class CantonService implements ICanton {

    @Autowired
    private CantonDao cantonDao;

    @Autowired
    private ProvinciaDao provinciaDao;

    @Autowired
    private CantonMapper cantonMapper;

    @Autowired
    private RestTemplate restTemplate;  // Inyectamos RestTemplate

    @Override
    public List<CantonDto> getAll() {
        try {
            List<Canton> cantones = cantonDao.findAll();
            return cantonMapper.toDtos(cantones);
        } catch (RuntimeException e) {
            throw new CustomRuntimeException(
                    "Error al obtener los cantones",
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "500"
            );
        }
    }

    @Override
    public CantonDto getById(Long id) {
        Canton canton = cantonDao.findById(id)
                .orElseThrow(() -> new CustomRuntimeException(
                        "Registro no encontrado",
                        HttpStatus.NOT_FOUND,
                        "404"
                ));

        return cantonMapper.toDto(canton);
    }

    @Override
    @Transactional
    public CantonDto create(CantonCreateDto dto) {
        try {
            Provincia provincia = provinciaDao.findById(dto.getProvincia())
                    .orElseThrow(() -> new CustomRuntimeException(
                            "La provincia ingresada no existe",
                            HttpStatus.NOT_FOUND,
                            "404"
                    ));

            Canton canton = cantonMapper.toEntity(dto);
            canton.setProvincia(provincia);
            Canton newCanton = cantonDao.save(canton);

            return cantonMapper.toDto(newCanton);
        } catch (RuntimeException e) {
            throw new CustomRuntimeException(
                    "Error al crear el cantón",
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "500"
            );
        }
    }

    @Override
    @Transactional
    public CantonDto update(CantonUpdateDto dto) {
        Canton cantonSearch = cantonDao.findById(dto.getId())
                .orElseThrow(() -> new CustomRuntimeException(
                        "Registro no encontrado",
                        HttpStatus.NOT_FOUND,
                        "404"
                ));

        Canton beforeUpdate = new Canton();
        BeanUtils.copyProperties(cantonSearch, beforeUpdate);

        fieldsUpdate(cantonSearch, dto);

        if (!cantonSearch.equals(beforeUpdate)) {
            Canton cantonUpdate = cantonDao.save(cantonSearch);
            return cantonMapper.toDto(cantonUpdate);
        }

        return cantonMapper.toDto(cantonSearch);
    }

    @Override
    public void fieldsUpdate(Canton destino, CantonUpdateDto origen) {
        Optional.ofNullable(origen.getNombreCanton()).ifPresent(destino::setNombreCanton);
        Optional.ofNullable(origen.getEstado()).ifPresent(destino::setEstado);
        Optional.ofNullable(origen.getProvincia()).ifPresent(id -> {
            destino.setProvincia(
                    provinciaDao.findById(id).orElseThrow(() -> new CustomRuntimeException(
                            "La provincia ingresada no existe",
                            HttpStatus.NOT_FOUND,
                            "404"
                    ))
            );
        });
    }

    @Override
    public void delete(Long id) {
        Canton canton = cantonDao.findById(id)
                .orElseThrow(() -> new CustomRuntimeException(
                        "Registro no encontrado",
                        HttpStatus.NOT_FOUND,
                        "404"
                ));

        cantonDao.delete(canton);
    }

    // Método para obtener los cantones desde una API externa usando RestTemplate
    public List<CantonDto> getCantonesFromApi() {
        try {
            String url = ApiUrlsConfig.API_CANTONES_URL;  // Usamos la URL de la API para cantones
            return restTemplate.getForObject(url, List.class);
        } catch (Exception e) {
            throw new CustomRuntimeException(
                    "Error al obtener los cantones desde la API externa",
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "500"
            );
        }
    }
}
