package com.ug.ec.service;

import com.ug.ec.dao.DetalleCatalogoDao;
import com.ug.ec.dto.DetalleCatalogoDto;
import com.ug.ec.interfaces.IDetalleCatalogo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DetalleCatalogoService implements IDetalleCatalogo {
    @Autowired
    private DetalleCatalogoDao detalleCatalogoDao;

    @Override
    public List<DetalleCatalogoDto> getAll() {
        return List.of();
    }

    @Override
    public DetalleCatalogoDto getById(Long id) {
        return null;
    }

    @Override
    public DetalleCatalogoDto create(DetalleCatalogoDto detalleCatalogoDto) {
        return null;
    }

    @Override
    public DetalleCatalogoDto update(Long id, DetalleCatalogoDto detalleCatalogoDto) {
        return null;
    }

    @Override
    public void delete(Long id) {

    }
}
