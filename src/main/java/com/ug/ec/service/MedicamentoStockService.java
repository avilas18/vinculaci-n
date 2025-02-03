package com.ug.ec.service;

import com.ug.ec.dao.MedicamentoStockDao;
import com.ug.ec.domain.MedicamentoStock;
import com.ug.ec.dto.MedicamentoStockDto;
import com.ug.ec.interfaces.IMedicamentoStock;
import com.ug.ec.mapper.MedicamentoStockMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MedicamentoStockService implements IMedicamentoStock {
    @Autowired
    private MedicamentoStockDao medicamentoStockDao;

    @Autowired
    private MedicamentoStockMapper medicamentoStockMapper;

    @Override
    public List<MedicamentoStockDto> getAll() {
        List<MedicamentoStock> medicamentosStocks = medicamentoStockDao.findAll();
        return medicamentoStockMapper.toMedicamentosStocksDtos(medicamentosStocks);
    }

    @Override
    public MedicamentoStockDto getById(Long id) {
        MedicamentoStock medicamentoStock = medicamentoStockDao.findById(id)
                .orElseThrow(() -> new RuntimeException("Id del stock del medicamento no econtrado"));
        return medicamentoStockMapper.toMedicamentoStockDto(medicamentoStock);
    }

    @Override
    public MedicamentoStockDto create(MedicamentoStockDto medicamentoStockDto) {
        MedicamentoStock medicamentoStock = medicamentoStockMapper.toMedicamentoStock(medicamentoStockDto);
        MedicamentoStock newMedicamentoStock = medicamentoStockDao.save(medicamentoStock);
        return medicamentoStockMapper.toMedicamentoStockDto(newMedicamentoStock);
    }

    @Override
    public MedicamentoStockDto update(Long id, MedicamentoStockDto medicamentoStockDto) {
        MedicamentoStock medicamentoStock = medicamentoStockDao.findById(id)
                .orElseThrow(() -> new RuntimeException("Id del stock del medicamento no econtrado"));

        medicamentoStock.setNombreMedicamento(medicamentoStockDto.getNombre());
        medicamentoStock.setPresentacion(medicamentoStockDto.getPresentacion());
        medicamentoStock.setConcentracion(medicamentoStockDto.getConcentracion());
        medicamentoStock.setLaboratorioFabricante(medicamentoStockDto.getLaboratorioFabricante());
        medicamentoStock.setLote(medicamentoStockDto.getLote());
        medicamentoStock.setRegistroSanitario(medicamentoStockDto.getRegistroSanitario());
        medicamentoStock.setInformacionExtra(medicamentoStockDto.getInformacionExtra());
        medicamentoStock.setUbicacionAlmacen(medicamentoStockDto.getUbicacionAlamacen());
        medicamentoStock.setObservaciones(medicamentoStockDto.getObservaciones());
        medicamentoStock.setStockActual(medicamentoStockDto.getStokActual());

        MedicamentoStock updatedMedicamentoStock = medicamentoStockDao.save(medicamentoStock);

        return medicamentoStockMapper.toMedicamentoStockDto(updatedMedicamentoStock);
    }

    @Override
    public void delete(Long id) {
        if (medicamentoStockDao.existsById(id)) {
            medicamentoStockDao.deleteById(id);
        } else {
            throw new RuntimeException("Id del stock del medicamento no encontrado");
        }
    }
}
