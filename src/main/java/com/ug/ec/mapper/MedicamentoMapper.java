package com.ug.ec.mapper;

import com.ug.ec.domain.Medicamento;
import com.ug.ec.domain.MedicamentoStock;
import com.ug.ec.dto.medicamento.MedicamentoCreateDto;
import com.ug.ec.dto.medicamento.MedicamentoDto;
import com.ug.ec.dto.medicamento.MedicamentoSearchDto;
import com.ug.ec.dto.medicamento.MedicamentoUpdateDto;
import com.ug.ec.dto.medicamento_stock.MedicamentoStockCreateDto;
import com.ug.ec.dto.medicamento_stock.MedicamentoStockSearchDto;
import org.modelmapper.ModelMapper;
import org.modelmapper.PropertyMap;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class MedicamentoMapper {
    private final ModelMapper mapper = new ModelMapper();

    public MedicamentoMapper() {
        this.customMedicamentoCreate();
        this.customMedicamentoSearchDto();
    }

    private void customMedicamentoSearchDto() {
        mapper.addMappings(new PropertyMap<Medicamento, MedicamentoSearchDto>() {
            @Override
            protected void configure() {
                map(source.getProveedor().getNombreProveedor(), destination.getProveedor().getNombreProveedor());
                map(source.getProveedor().getRuc(), destination.getProveedor().getRuc());
            }
        });

    }

    private void customMedicamentoCreate() {
        mapper.addMappings(new PropertyMap<MedicamentoCreateDto, Medicamento>() {
            @Override
            protected void configure() {
                map(source.getProveedor(), destination.getProveedor().getId());
            }
        });
    }

    public List<MedicamentoDto> toDtos(List<Medicamento> medicamentos) {
        return medicamentos.stream()
                .map(medicamento -> mapper.map(medicamento, MedicamentoDto.class))
                .collect(Collectors.toList());
    }

    public MedicamentoDto toDto(Medicamento medicamento) {
        return mapper.map(medicamento, MedicamentoDto.class);
    }

    public MedicamentoSearchDto toSearchDto(Medicamento medicamento) {
        return mapper.map(medicamento, MedicamentoSearchDto.class);
    }

    public Medicamento toEntity(MedicamentoDto dto) {
        return mapper.map(dto, Medicamento.class);
    }
    public Medicamento toEntity(MedicamentoCreateDto dto) {
        return mapper.map(dto, Medicamento.class);
    }
    public Medicamento toEntity(MedicamentoUpdateDto dto) {
        return mapper.map(dto, Medicamento.class);
    }
}
