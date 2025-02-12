package com.ug.ec.service;

import com.ug.ec.dao.MedicamentoDao;
import com.ug.ec.dao.MedicamentoStockDao;
import com.ug.ec.domain.Medicamento;
import com.ug.ec.domain.MedicamentoStock;
import com.ug.ec.dto.medicamento_stock.MedicamentoStockCreateDto;
import com.ug.ec.dto.medicamento_stock.MedicamentoStockDto;
import com.ug.ec.dto.medicamento_stock.MedicamentoStockSearchDto;
import com.ug.ec.dto.medicamento_stock.MedicamentoStockUpdateDto;
import com.ug.ec.exception.CustomRuntimeException;
import com.ug.ec.interfaces.IMedicamentoStock;
import com.ug.ec.mapper.MedicamentoStockMapper;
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
public class MedicamentoStockService implements IMedicamentoStock {

    @Autowired
    private MedicamentoStockDao medicamentoStockDao;

    @Autowired
    private MedicamentoDao medicamentoDao;

    @Autowired
    private MedicamentoStockMapper medicamentoStockMapper;

    @Autowired
    private RestTemplate restTemplate;  // Asegúrate de tener RestTemplate configurado

    @Autowired
    private ApiUrlsConfig apiUrlsConfig;  // Inyección de la clase de configuración

    @Override
    public List<MedicamentoStockDto> getAll() {
        try {
            List<MedicamentoStock> medicamentosStocks = medicamentoStockDao.findAll();
            return medicamentoStockMapper.toDtos(medicamentosStocks);

        } catch (RuntimeException e) {
            throw new CustomRuntimeException(
                    e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "500"
            );
        }
    }

    @Override
    public MedicamentoStockSearchDto getById(Long id) {
        MedicamentoStock medicamentoStock = medicamentoStockDao.findById(id)
                .orElseThrow(() ->
                        new CustomRuntimeException(
                                "Registro no encontrado",
                                HttpStatus.NOT_FOUND,
                                "404"
                        )
                );

        return medicamentoStockMapper.toSearchDto(medicamentoStock);
    }

    @Override
    @Transactional
    public MedicamentoStockDto create(MedicamentoStockCreateDto dto) {
        Medicamento medicamento = medicamentoDao.findById(dto.getMedicamento())
                .orElseThrow(() ->
                        new CustomRuntimeException(
                                "El medicamento ingresado no existe",
                                HttpStatus.NOT_FOUND,
                                "404"
                        )
                );

        MedicamentoStock medicamentoStock = medicamentoStockMapper.toEntity(dto);
        medicamentoStock.setMedicamento(medicamento);

        MedicamentoStock newMedicamentoStock = medicamentoStockDao.save(medicamentoStock);
        return medicamentoStockMapper.toDto(newMedicamentoStock);
    }

    @Override
    @Transactional
    public MedicamentoStockDto update(MedicamentoStockUpdateDto dto) {
        MedicamentoStock medicamentoStockSearch = medicamentoStockDao.findById(dto.getId())
                .orElseThrow(() -> new CustomRuntimeException(
                                "Registro no encontrado",
                                HttpStatus.NOT_FOUND,
                                "404"
                        )
                );

        MedicamentoStock beforeUpdate = new MedicamentoStock();
        BeanUtils.copyProperties(medicamentoStockSearch, beforeUpdate);

        fieldsUpdate(medicamentoStockSearch, dto);

        if (!medicamentoStockSearch.equals(beforeUpdate)) {
            MedicamentoStock medicamentoStockUpdate = medicamentoStockDao.save(medicamentoStockSearch);
            return medicamentoStockMapper.toDto(medicamentoStockUpdate);
        }

        return medicamentoStockMapper.toDto(medicamentoStockSearch);
    }

    @Override
    public void fieldsUpdate(MedicamentoStock destino, MedicamentoStockUpdateDto origen) {
        Optional.ofNullable(origen.getMedicamento()).ifPresent(id -> {
            destino.setMedicamento(
                    medicamentoDao.findById(id).orElseThrow(() -> new CustomRuntimeException(
                                    "El medicamento ingresado no existe",
                                    HttpStatus.NOT_FOUND,
                                    "404"
                            )
                    )
            );
        });
        Optional.ofNullable(origen.getNombreMedicamento()).ifPresent(destino::setNombreMedicamento);
        Optional.ofNullable(origen.getPresentacion()).ifPresent(destino::setPresentacion);
        Optional.ofNullable(origen.getConcentracion()).ifPresent(destino::setConcentracion);
        Optional.ofNullable(origen.getLaboratorioFabricante()).ifPresent(destino::setLaboratorioFabricante);
        Optional.ofNullable(origen.getFechaFabricacion()).ifPresent(destino::setFechaFabricacion);
        Optional.ofNullable(origen.getFechaCaducidad()).ifPresent(destino::setFechaCaducidad);
        Optional.ofNullable(origen.getLote()).ifPresent(destino::setLote);
        Optional.ofNullable(origen.getRegistroSanitario()).ifPresent(destino::setRegistroSanitario);
        Optional.ofNullable(origen.getInformacionExtra()).ifPresent(destino::setInformacionExtra);
        Optional.ofNullable(origen.getCodigoBarra()).ifPresent(destino::setCodigoBarra);
        Optional.of(origen.getStockInicial()).ifPresent(destino::setStockInicial);
        Optional.of(origen.getStockActual()).ifPresent(destino::setStockActual);
        Optional.ofNullable(origen.getUbicacionAlmacen()).ifPresent(destino::setUbicacionAlmacen);
        Optional.ofNullable(origen.getObservaciones()).ifPresent(destino::setObservaciones);
        Optional.ofNullable(origen.getFechaUltimaReposicion()).ifPresent(destino::setFechaUltimaReposicion);
        Optional.ofNullable(origen.getFechaProximaReposicion()).ifPresent(destino::setFechaProximaReposicion);
        Optional.ofNullable(origen.getReponsableIngreso()).ifPresent(destino::setReponsableIngreso);
    }

    @Override
    public void delete(Long id) {
        MedicamentoStock medicamentoStock = medicamentoStockDao.findById(id)
                .orElseThrow(() ->
                        new CustomRuntimeException(
                                "Registro no encontrado",
                                HttpStatus.NOT_FOUND,
                                "404"
                        )
                );

        medicamentoStockDao.delete(medicamentoStock);
    }

    // Nuevo método que obtiene los datos desde la API externa
    public List<MedicamentoStockDto> getMedicamentosStockFromApi() {
        try {
            String url = ApiUrlsConfig.API_MEDICAMENTOSSOTCK_URL;  // Accedemos a la URL configurada
            return restTemplate.getForObject(url, List.class);
        } catch (Exception e) {
            throw new CustomRuntimeException(
                    "Error al obtener los medicamentos stock desde la API externa",
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "500"
            );
        }
    }
}
