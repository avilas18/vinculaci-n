package com.ug.ec.interfaces;

import com.ug.ec.dto.ProveedorDto;

import java.util.List;

public interface IProveedor {
	List<ProveedorDto> getAll();
	ProveedorDto getById(Long id);
	ProveedorDto create(ProveedorDto proveedorDto);
	ProveedorDto update(Long id, ProveedorDto proveedorDto);
	void delete(Long id);
}
