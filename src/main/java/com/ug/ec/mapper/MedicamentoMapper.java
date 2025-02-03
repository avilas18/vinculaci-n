package com.ug.ec.mapper;

import com.ug.ec.domain.Medicamento;
import com.ug.ec.dto.MedicamentoDto;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class MedicamentoMapper {
    private final ModelMapper mapper = new ModelMapper();

    public List<MedicamentoDto> toMedicamentoDtos(List<Medicamento> medicamentos) {
        return medicamentos.stream()
                .map(medicamento -> mapper.map(medicamento, MedicamentoDto.class))
                .collect(Collectors.toList());
    }

    public Medicamento toMedicamento(MedicamentoDto medicamentoDto) {
        return mapper.map(medicamentoDto, Medicamento.class);
    }

    public MedicamentoDto toMedicamentoDto(Medicamento medicamento) {
        return mapper.map(medicamento, MedicamentoDto.class);
    }
}
