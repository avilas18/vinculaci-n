package com.ug.ec.service;

import com.ug.ec.config.ApiUrlsConfig;
import com.ug.ec.dao.PuebloDao;
import com.ug.ec.domain.Pueblo;
import com.ug.ec.dto.pueblo.PuebloDto;
import com.ug.ec.exception.CustomRuntimeException;
import com.ug.ec.interfaces.IPueblo;
import com.ug.ec.mapper.PuebloMapper;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Optional;

@Service
public class PuebloService implements IPueblo {
    @Autowired
    private PuebloDao puebloDao;

    @Autowired
    private PuebloMapper puebloMapper;

    @Autowired
    private RestTemplate restTemplate;  // Inyectar RestTemplate

    @Override
    public List<PuebloDto> getAll() {
        try {
            List<Pueblo> pueblos = puebloDao.findAll();
            if (pueblos.isEmpty()) {
                // Si no hay pueblos en la base de datos, obtenemos desde la API externa
                return getPueblosFromApi();
            }
            return puebloMapper.toDtos(pueblos);
        } catch (RuntimeException e) {
            throw new CustomRuntimeException(
                    e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "500"
            );
        }
    }

    private List<PuebloDto> getPueblosFromApi() {
        try {
            // Usamos la URL estática de la clase ApiUrlsConfig
            String url = ApiUrlsConfig.API_PUEBLOS_URL;  // Accedemos a la URL de pueblos
            return restTemplate.getForObject(url, List.class);
        } catch (Exception e) {
            throw new CustomRuntimeException(
                    "Error al obtener los pueblos desde la API externa",
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "500"
            );
        }
    }

    @Override
    public PuebloDto getById(Long id) {
        Pueblo pueblo = puebloDao.findById(id).orElseThrow(() -> new CustomRuntimeException(
                "Registro no encontrado",
                HttpStatus.NOT_FOUND,
                "404"
        ));

        return puebloMapper.toDto(pueblo);
    }

    @Override
    @Transactional
    public PuebloDto create(PuebloDto dto) {
        try {
            Pueblo pueblo = puebloMapper.toEntity(dto);
            Pueblo savedPueblo = puebloDao.save(pueblo);
            return puebloMapper.toDto(savedPueblo);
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
    public PuebloDto update(PuebloDto dto) {
        Pueblo puebloSearch = puebloDao.findById(dto.getId())
                .orElseThrow(() -> new CustomRuntimeException(
                        "Registro no encontrado",
                        HttpStatus.NOT_FOUND,
                        "404"
                ));

        Pueblo beforeUpdate = new Pueblo();
        BeanUtils.copyProperties(puebloSearch, beforeUpdate);

        fieldsUpdate(puebloSearch, dto);

        if (!puebloSearch.equals(beforeUpdate)) {
            Pueblo puebloUpdate = puebloDao.save(puebloSearch);
            return puebloMapper.toDto(puebloUpdate);
        }

        return puebloMapper.toDto(puebloSearch);
    }

    @Override
    public void fieldsUpdate(Pueblo destino, PuebloDto origen) {
        Optional.ofNullable(origen.getNombrePueblo()).ifPresent(destino::setNombrePueblo);
    }

    @Override
    public void delete(Long id) {
        Pueblo pueblo = puebloDao.findById(id).orElseThrow(() -> new CustomRuntimeException(
                "Registro no encontrado",
                HttpStatus.NOT_FOUND,
                "404"
        ));

        puebloDao.delete(pueblo);
    }
}