package com.ug.ec.mapper;

import com.ug.ec.domain.MedicamentoStock;
import com.ug.ec.dto.medicamento_stock.MedicamentoStockCreateDto;
import com.ug.ec.dto.medicamento_stock.MedicamentoStockDto;
import com.ug.ec.dto.medicamento_stock.MedicamentoStockSearchDto;
import com.ug.ec.dto.medicamento_stock.MedicamentoStockUpdateDto;
import org.modelmapper.ModelMapper;
import org.modelmapper.PropertyMap;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class MedicamentoStockMapper {

    private final ModelMapper mapper = new ModelMapper();

    public MedicamentoStockMapper() {
        this.customMedicamentoStockCreate();
        this.customMedicamentoStockSearchDto();
    }

    private void customMedicamentoStockSearchDto() {
        mapper.addMappings(new PropertyMap<MedicamentoStock, MedicamentoStockSearchDto>() {
            @Override
            protected void configure() {
                map(source.getMedicamento().getNombre(), destination.getMedicamento().getNombre());
                map(source.getMedicamento().getDescripcion(), destination.getMedicamento().getDescripcion());
            }
        });

    }

    private void customMedicamentoStockCreate() {
        mapper.addMappings(new PropertyMap<MedicamentoStockCreateDto, MedicamentoStock>() {
            @Override
            protected void configure() {
                map(source.getMedicamento(), destination.getMedicamento().getId());
            }
        });
    }

    public List<MedicamentoStockDto> toDtos(List<MedicamentoStock> medicamentosStocks) {
        return medicamentosStocks.stream()
                .map(medicamentoStock -> mapper.map(medicamentoStock, MedicamentoStockDto.class))
                .collect(Collectors.toList());
    }

    public MedicamentoStockDto toDto(MedicamentoStock medicamentoStock) {
        return mapper.map(medicamentoStock, MedicamentoStockDto.class);
    }

    public MedicamentoStockSearchDto toSearchDto(MedicamentoStock medicamentoStock) {
        return mapper.map(medicamentoStock, MedicamentoStockSearchDto.class);
    }

    public MedicamentoStock toEntity(MedicamentoStockDto dto) {
        return mapper.map(dto, MedicamentoStock.class);
    }
    public MedicamentoStock toEntity(MedicamentoStockCreateDto dto) {
        return mapper.map(dto, MedicamentoStock.class);
    }
    public MedicamentoStock toEntity(MedicamentoStockUpdateDto dto) {
        return mapper.map(dto, MedicamentoStock.class);
    }


}
