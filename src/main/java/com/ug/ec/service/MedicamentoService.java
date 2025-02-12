package com.ug.ec.service;

import com.ug.ec.dao.MedicamentoDao;
import com.ug.ec.dao.ProveedorDao;
import com.ug.ec.domain.Medicamento;
import com.ug.ec.domain.Proveedor;
import com.ug.ec.dto.medicamento.MedicamentoCreateDto;
import com.ug.ec.dto.medicamento.MedicamentoDto;
import com.ug.ec.dto.medicamento.MedicamentoSearchDto;
import com.ug.ec.dto.medicamento.MedicamentoUpdateDto;
import com.ug.ec.exception.CustomRuntimeException;
import com.ug.ec.interfaces.IMedicamento;
import com.ug.ec.mapper.MedicamentoMapper;
import com.ug.ec.config.ApiUrlsConfig;  // Inyecta la clase de configuración
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Optional;

@Service
public class MedicamentoService implements IMedicamento {
    @Autowired
    private MedicamentoDao medicamentoDao;

    @Autowired
    private ProveedorDao proveedorDao;

    @Autowired
    private MedicamentoMapper medicamentoMapper;

    @Autowired
    private RestTemplate restTemplate;  // Asegúrate de tener RestTemplate configurado

    @Override
    public List<MedicamentoDto> getAll() {
        try {
            List<Medicamento> medicamentos = medicamentoDao.findAll();
            return medicamentoMapper.toDtos(medicamentos);
        } catch (RuntimeException e) {
            throw new CustomRuntimeException(
                    e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "500"
            );
        }
    }

    @Override
    public MedicamentoSearchDto getById(Long id) {
        Medicamento medicamento = medicamentoDao.findById(id)
                .orElseThrow(() -> new CustomRuntimeException(
                        "Registro no encontrado",
                        HttpStatus.NOT_FOUND,
                        "404"
                ));

        return medicamentoMapper.toSearchDto(medicamento);
    }

    @Override
    @Transactional
    public MedicamentoDto create(MedicamentoCreateDto dto) {
        Proveedor proveedor = proveedorDao.findById(dto.getProveedor())
                .orElseThrow(() -> new CustomRuntimeException(
                        "El proveedor ingresado no existe",
                        HttpStatus.NOT_FOUND,
                        "404"
                ));

        Medicamento medicamento = medicamentoMapper.toEntity(dto);
        medicamento.setProveedor(proveedor);

        Medicamento newMedicamento = medicamentoDao.save(medicamento);
        return medicamentoMapper.toDto(newMedicamento);
    }

    @Override
    @Transactional
    public MedicamentoDto update(MedicamentoUpdateDto dto) {
        Medicamento medicamentoSearch = medicamentoDao.findById(dto.getId())
                .orElseThrow(() -> new CustomRuntimeException(
                        "Registro no encontrado",
                        HttpStatus.NOT_FOUND,
                        "404"
                ));

        Medicamento beforeUpdate = new Medicamento();
        BeanUtils.copyProperties(medicamentoSearch, beforeUpdate);

        fieldsUpdate(medicamentoSearch, dto);

        if (!medicamentoSearch.equals(beforeUpdate)) {
            Medicamento medicamentoUpdate = medicamentoDao.save(medicamentoSearch);
            return medicamentoMapper.toDto(medicamentoUpdate);
        }

        return medicamentoMapper.toDto(medicamentoSearch);
    }

    @Override
    public void fieldsUpdate(Medicamento destino, MedicamentoUpdateDto origen) {
        Optional.ofNullable(origen.getProveedor()).ifPresent(id -> {
            destino.setProveedor(
                    proveedorDao.findById(id).orElseThrow(() -> new CustomRuntimeException(
                            "El proveedor ingresado no existe",
                            HttpStatus.NOT_FOUND,
                            "404"
                    ))
            );
        });

        Optional.ofNullable(origen.getNombre()).ifPresent(destino::setNombre);
        Optional.ofNullable(origen.getDescripcion()).ifPresent(destino::setDescripcion);
        Optional.ofNullable(origen.getPrecio()).ifPresent(destino::setPrecio);
    }

    @Override
    public void delete(Long id) {
        Medicamento medicamento = medicamentoDao.findById(id)
                .orElseThrow(() -> new CustomRuntimeException(
                        "Registro no encontrado",
                        HttpStatus.NOT_FOUND,
                        "404"
                ));

        medicamentoDao.delete(medicamento);
    }

    // Nuevo método que obtiene los datos desde la API externa
    public List<MedicamentoDto> getMedicamentosFromApi() {
        try {
            String url = ApiUrlsConfig.API_MEDICAMENTOS_URL;  // Accedemos a la URL de medicamentos
            return restTemplate.getForObject(url, List.class);
        } catch (Exception e) {
            throw new CustomRuntimeException(
                    "Error al obtener los medicamentos desde la API externa",
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "500"
            );
        }
    }
}
