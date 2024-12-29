package com.ug.ec.service;

import com.ug.ec.dao.CantonDao;
import com.ug.ec.domain.Canton;
import com.ug.ec.dto.CantonDto;
import com.ug.ec.mapper.CantonMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CantonService {

    @Autowired
    private CantonDao cantonDao;

    @Autowired
    private CantonMapper cantonMapper;

    /**
     * Obtiene todos los cantones.
     *
     * @return Lista de CantonDto o null si no hay datos.
     */
    public List<CantonDto> getAll() {
        List<Canton> cantones = cantonDao.findAll();

        if (cantones.isEmpty()) {
            return null;
        }

        return cantonMapper.toCantonDtos(cantones);
    }

    /**
     * Obtiene un cantón por ID.
     *
     * @param id Identificador del cantón.
     * @return CantonDto o null si no se encuentra.
     */
    public CantonDto getById(Long id) {
        Canton canton = cantonDao.findById(id).orElse(null);

        if (canton == null) {
            return null;
        }

        return cantonMapper.toCantonDto(canton);
    }

    /**
     * Crea un nuevo cantón.
     *
     * @param cantonDto Datos del cantón.
     * @return CantonDto creado.
     */
    public CantonDto create(CantonDto cantonDto) {
        Canton canton = cantonMapper.toCanton(cantonDto);
        Canton newCanton = cantonDao.save(canton);
        return cantonMapper.toCantonDto(newCanton);
    }

    /**
     * Actualiza un cantón existente.
     *
     * @param id        Identificador del cantón a actualizar.
     * @param cantonDto Datos del cantón actualizado.
     * @return CantonDto actualizado o null si no se encuentra.
     */
    public CantonDto update(Long id, CantonDto cantonDto) {
        if (!cantonDao.existsById(id)) {
            return null;
        }

        Canton canton = cantonMapper.toCanton(cantonDto);
      //  canton.setId(id); // Aseguramos que el ID sea el correcto
        Canton updatedCanton = cantonDao.save(canton);

        return cantonMapper.toCantonDto(updatedCanton);
    }

    /**
     * Elimina un cantón por ID.
     *
     * @param id Identificador del cantón a eliminar.
     */
    public void delete(Long id) {
        if (cantonDao.existsById(id)) {
            cantonDao.deleteById(id);
        }
    }
}