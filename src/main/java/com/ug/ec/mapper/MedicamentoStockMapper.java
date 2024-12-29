package com.ug.ec.mapper;

import com.ug.ec.domain.MedicamentoStock;
import com.ug.ec.dto.MedicamentoStockDto;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class MedicamentoStockMapper {

    private final ModelMapper mapper = new ModelMapper();

    public List<MedicamentoStockDto> toMedicamentosStocksDtos(List<MedicamentoStock> medicamentosStocks) {
        return medicamentosStocks.stream()
                .map(medicamentoStock -> mapper.map(medicamentoStock, MedicamentoStockDto.class))
                .collect(Collectors.toList());
    }

    public MedicamentoStock toMedicamentoStock(MedicamentoStockDto medicamentoStockDto) {
        return mapper.map(medicamentoStockDto, MedicamentoStock.class);
    }

    public MedicamentoStockDto toMedicamentoStockDto(MedicamentoStock medicamentoStock) {
        return mapper.map(medicamentoStock, MedicamentoStockDto.class);
    }
}
