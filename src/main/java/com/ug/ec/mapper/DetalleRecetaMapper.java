package com.ug.ec.mapper;

import com.ug.ec.domain.DetalleCatalogo;
import com.ug.ec.domain.DetalleReceta;
import com.ug.ec.domain.Medicamento;
import com.ug.ec.domain.Paciente;
import com.ug.ec.dto.detalle_catalogo.DetalleCatalogoCreateDto;
import com.ug.ec.dto.detalle_catalogo.DetalleCatalogoDto;
import com.ug.ec.dto.detalle_catalogo.DetalleCatalogoSearchDto;
import com.ug.ec.dto.detalle_catalogo.DetalleCatalogoUpdateDto;
import com.ug.ec.dto.detalle_receta.DetalleRecetaCreateDto;
import com.ug.ec.dto.detalle_receta.DetalleRecetaDto;
import com.ug.ec.dto.detalle_receta.DetalleRecetaSearchDto;
import com.ug.ec.dto.detalle_receta.DetalleRecetaUpdateDto;
import com.ug.ec.dto.medicamento.MedicamentoNameDto;
import com.ug.ec.dto.paciente.PacienteNameDto;
import org.modelmapper.Converter;
import org.modelmapper.ModelMapper;
import org.modelmapper.PropertyMap;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Component
public class DetalleRecetaMapper {
    private final ModelMapper mapper = new ModelMapper();

    public DetalleRecetaMapper() {
        customDetalleRecetaCreate();
        customDetalleRecetaSearchDto();
    }

    private void customDetalleRecetaSearchDto() {
        mapper.addMappings(new PropertyMap<DetalleReceta, DetalleRecetaSearchDto>() {
            @Override
            protected void configure() {
                map(source.getReceta().getObservaciones(), destination.getReceta().getObservaciones());
                map(source.getReceta().getIndicaciones(), destination.getReceta().getIndicaciones());
                using((Converter<Set<Medicamento>, Set<MedicamentoNameDto>>) ctx ->
                        ctx.getSource().stream()
                                .map(medicamento -> {
                                    MedicamentoNameDto medicamentoNameDto = new MedicamentoNameDto();
                                    medicamentoNameDto.setNombre(medicamento.getNombre());
                                    medicamentoNameDto.setDescripcion(medicamento.getDescripcion());
                                    return medicamentoNameDto;
                                })
                                .collect(Collectors.toSet()));

            }
        });
    }

    private void customDetalleRecetaCreate() {
        mapper.addMappings(new PropertyMap<DetalleRecetaCreateDto, DetalleReceta>() {
            @Override
            protected void configure() {
                map(source.getReceta(), destination.getReceta().getId());
                using((Converter<Set<Long>, Set<Medicamento>>) ctx ->
                        ctx.getSource().stream()
                                .map(id -> {
                                    Medicamento medicamento = new Medicamento();
                                    medicamento.setId(id); // Solo asignamos el ID
                                    return medicamento;
                                })
                                .collect(Collectors.toSet()));
            }
        });
    }

    public List<DetalleRecetaDto> toDtos(List<DetalleReceta> detalleRecetas) {
        return detalleRecetas.stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }
    public DetalleRecetaDto toDto(DetalleReceta detalleReceta) {
        return mapper.map(detalleReceta, DetalleRecetaDto.class);
    }
    public DetalleRecetaSearchDto toSearchDto(DetalleReceta detalleReceta) {
        return mapper.map(detalleReceta, DetalleRecetaSearchDto.class);
    }

    public DetalleReceta toEntity(DetalleRecetaDto dto) {
        return mapper.map(dto, DetalleReceta.class);
    }
    public DetalleReceta toEntity(DetalleRecetaCreateDto dto) {
        return mapper.map(dto, DetalleReceta.class);
    }
    public DetalleReceta toEntity(DetalleRecetaUpdateDto dto) {
        return mapper.map(dto, DetalleReceta.class);
    }

}
