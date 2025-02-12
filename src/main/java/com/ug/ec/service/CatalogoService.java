package com.ug.ec.service;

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

import java.util.List;
import java.util.Optional;

@Service
public class CatalogoService implements ICatalogo {

    @Autowired
    private CatalogoDao catalogoDao;

    @Autowired
    private CatalogoMapper catalogoMapper;

    @Override
    public List<CatalogoDto> getAll() {
        try {
            List<Catalogo> catalogos = catalogoDao.findAll();

            return catalogoMapper.toDtos(catalogos);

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