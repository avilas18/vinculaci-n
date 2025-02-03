package com.ug.ec.mapper;

import com.ug.ec.domain.Proveedor;
import com.ug.ec.dto.ProveedorDto;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class ProveedorMapper {

    private final ModelMapper mapper = new ModelMapper();

    public List<ProveedorDto> toProveedoresDtos(List<Proveedor> proveedores) {
        return proveedores.stream()
                .map(proveedor -> mapper.map(proveedor, ProveedorDto.class))
                .collect(Collectors.toList());
    }

    public Proveedor toProveedor(ProveedorDto proveedorDto) {
        return mapper.map(proveedorDto, Proveedor.class);
    }

    public ProveedorDto toProveedorDto(Proveedor proveedor) {
        return mapper.map(proveedor, ProveedorDto.class);
    }
}
