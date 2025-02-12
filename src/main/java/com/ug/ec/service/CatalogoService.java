package com.ug.ec.service;

import com.ug.ec.config.ApiUrlsConfig;
import com.ug.ec.dao.CatalogoDao;
import com.ug.ec.domain.Catalogo;
import com.ug.ec.dto.catalogo.CatalogoDto;
import com.ug.ec.exception.CustomRuntimeException;
import com.ug.ec.interfaces.ICatalogo;
import com.ug.ec.mapper.CatalogoMapper;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Optional;

@Service
public class CatalogoService implements ICatalogo {

    @Autowired
    private CatalogoDao catalogoDao;

    @Autowired
    private CatalogoMapper catalogoMapper;

    @Autowired
    private RestTemplate restTemplate;  // Inyectamos RestTemplate para hacer llamadas HTTP

    @Override
    public List<CatalogoDto> getAll() {
        try {
            // Primero intentamos obtener los catálogos desde la base de datos
            List<Catalogo> catalogos = catalogoDao.findAll();
            if (catalogos.isEmpty()) {
                // Si no hay catálogos en la base de datos, los obtenemos desde la API externa
                return getCatalogosFromApi();
            }
            return catalogoMapper.toDtos(catalogos);
        } catch (RuntimeException e) {
            throw new CustomRuntimeException(
                    e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "500"
            );
        }
    }

    private List<CatalogoDto> getCatalogosFromApi() {
        try {
            // Usamos la URL estática de la clase ApiUrlsConfig para obtener los catálogos desde la API
            String url = ApiUrlsConfig.API_CATALOGOS_URL;  // Accedemos a la URL de catálogos
            return restTemplate.getForObject(url, List.class);  // Realizamos la llamada GET
        } catch (Exception e) {
            throw new CustomRuntimeException(
                    "Error al obtener los catálogos desde la API externa",
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "500"
            );
        }
    }

    @Override
    @Transactional
    public CatalogoDto getById(Long id) {
        Catalogo catalogo = catalogoDao.findById(id)
                .orElseThrow(
                        () -> new CustomRuntimeException(
                                "Registro no encontrado",
                                HttpStatus.NOT_FOUND,
                                "404"
                        )
                );

        return catalogoMapper.toDto(catalogo);
    }

    @Override
    public CatalogoDto create(CatalogoDto dto) {
        try {
            Catalogo catalogo = catalogoMapper.toEntity(dto);
            Catalogo newCatalogo = catalogoDao.save(catalogo);
            return catalogoMapper.toDto(newCatalogo);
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
    public CatalogoDto update(CatalogoDto dto) {
        Catalogo catalogoSearch = catalogoDao.findById(dto.getId())
                .orElseThrow(
                        () -> new CustomRuntimeException(
                                "Registro no encontrado",
                                HttpStatus.NOT_FOUND,
                                "404"
                        )
                );

        Catalogo beforeUpdate = new Catalogo();
        BeanUtils.copyProperties(catalogoSearch, beforeUpdate);

        fieldsUpdate(catalogoSearch, dto);

        if(!catalogoSearch.equals(beforeUpdate)) {
            Catalogo catalogoUpdate = catalogoDao.save(catalogoSearch);
            return catalogoMapper.toDto(catalogoUpdate);
        }

        return catalogoMapper.toDto(catalogoSearch);
    }

    @Override
    public void fieldsUpdate(Catalogo destino, CatalogoDto origen) {
        Optional.ofNullable(origen.getNombreCatalogo()).ifPresent(destino::setNombreCatalogo);
        Optional.ofNullable(origen.getEstado()).ifPresent(destino::setEstado);
    }

    @Override
    public void delete(Long id) {
        Catalogo catalogo = catalogoDao.findById(id)
                .orElseThrow(
                        () -> new CustomRuntimeException(
                                "Registro no encontrado",
                                HttpStatus.NOT_FOUND,
                                "404"
                        )
                );

        catalogoDao.delete(catalogo);
    }
}
