package com.ug.ec.service;

import com.ug.ec.dao.MedicamentoDao;
import com.ug.ec.domain.Medicamento;
import com.ug.ec.dto.MedicamentoDto;
import com.ug.ec.interfaces.IMedicamento;
import com.ug.ec.mapper.MedicamentoMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MedicamentoService implements IMedicamento {
    @Autowired
    private MedicamentoDao medicamentoDao;

    @Autowired
    private MedicamentoMapper medicamentoMapper;

    @Override
    public List<MedicamentoDto> getAll() {
        List<Medicamento> medicamentos = medicamentoDao.findAll();
        return medicamentoMapper.toMedicamentoDtos(medicamentos);
    }

    @Override
    public MedicamentoDto getById(Long id) {
        Optional<Medicamento> medicamento = medicamentoDao.findById(id);
        return medicamento.map(medicamentoMapper::toMedicamentoDto).orElse(null);
    }

    @Override
    public MedicamentoDto create(MedicamentoDto medicamentoDto) {
        Medicamento medicamento = medicamentoMapper.toMedicamento(medicamentoDto);
        medicamentoDao.save(medicamento);
        return medicamentoDto;
    }

    @Override
    public MedicamentoDto update(Long id, MedicamentoDto medicamentoDto) {
        /*Optional<Medicamento> medicamentoOpt = medicamentoDao.findById(id);
        if (medicamentoOpt.isPresent()) {
            Medicamento medicamento = medicamentoOpt.get();
            medicamento = medicamentoMapper.toMedicamento(medicamentoDto);
            medicamento.setId(id); // Mantener el id
            medicamentoDao.save(medicamento);
            return medicamentoDto;
        }*/
        return null;
    }

    @Override
    public void delete(Long id) {
        medicamentoDao.deleteById(id);
    }
}
