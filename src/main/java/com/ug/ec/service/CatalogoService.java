package com.ug.ec.service;

import com.ug.ec.dao.CatalogoDao;
import com.ug.ec.domain.Catalogo;
import com.ug.ec.dto.CatalogoDto;
import com.ug.ec.mapper.CatalogoMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CatalogoService {

    @Autowired
    private CatalogoDao catalogoDao;

    @Autowired
    private CatalogoMapper catalogoMapper;

    /**
     * Obtiene todos los catálogos.
     *
     * @return Lista de CatalogoDto o null si no hay datos.
     */
    public List<CatalogoDto> getAll() {
        List<Catalogo> catalogos = catalogoDao.findAll();

        if (catalogos.isEmpty()) {
            return null;
        }

        return catalogoMapper.toCatalogoDtos(catalogos);
    }

    /**
     * Obtiene un catálogo por ID.
     *
     * @param id Identificador del catálogo.
     * @return CatalogoDto o null si no se encuentra.
     */
    public CatalogoDto getById(Long id) {
        Catalogo catalogo = catalogoDao.findById(id).orElse(null);

        if (catalogo == null) {
            return null;
        }

        return catalogoMapper.toCatalogoDto(catalogo);
    }

    /**
     * Crea un nuevo catálogo.
     *
     * @param catalogoDto Datos del catálogo.
     * @return CatalogoDto creado.
     */
    public CatalogoDto create(CatalogoDto catalogoDto) {
        Catalogo catalogo = catalogoMapper.toCatalogo(catalogoDto);
        Catalogo newCatalogo = catalogoDao.save(catalogo);
        return catalogoMapper.toCatalogoDto(newCatalogo);
    }

    /**
     * Actualiza un catálogo existente.
     *
     * @param id          Identificador del catálogo a actualizar.
     * @param catalogoDto Datos del catálogo actualizado.
     * @return CatalogoDto actualizado o null si no se encuentra.
     */
    public CatalogoDto update(Long id, CatalogoDto catalogoDto) {
        if (!catalogoDao.existsById(id)) {
            return null;
        }

        Catalogo catalogo = catalogoMapper.toCatalogo(catalogoDto);
       //catalogo.setId(id); // Aseguramos que el ID sea el correcto
        Catalogo updatedCatalogo = catalogoDao.save(catalogo);

        return catalogoMapper.toCatalogoDto(updatedCatalogo);
    }

    /**
     * Elimina un catálogo por ID.
     *
     * @param id Identificador del catálogo a eliminar.
     */
    public void delete(Long id) {
        if (catalogoDao.existsById(id)) {
            catalogoDao.deleteById(id);
        }
    }
}