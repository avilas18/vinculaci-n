package com.ug.ec.mapper;

import com.ug.ec.domain.Proveedor;
import com.ug.ec.dto.proveedor.ProveedorDto;
import com.ug.ec.dto.proveedor.ProveedorNameDto;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class ProveedorMapper {

    private final ModelMapper mapper = new ModelMapper();

    public List<ProveedorDto> toDtos(List<Proveedor> proveedores) {
        return proveedores.stream()
                .map(proveedor -> mapper.map(proveedor, ProveedorDto.class))
                .collect(Collectors.toList());
    }

    public ProveedorDto toDto(Proveedor proveedor) {
        return mapper.map(proveedor, ProveedorDto.class);
    }
    public ProveedorNameDto toSearchDto(Proveedor proveedor) {
        return mapper.map(proveedor, ProveedorNameDto.class);
    }

    public Proveedor toEntity(ProveedorDto proveedorDto) {
        return mapper.map(proveedorDto, Proveedor.class);
    }
}
