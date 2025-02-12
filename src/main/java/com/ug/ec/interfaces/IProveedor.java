package com.ug.ec.interfaces;

import java.util.List;

import com.ug.ec.domain.Proveedor;
import com.ug.ec.dto.proveedor.ProveedorDto;
import com.ug.ec.dto.proveedor.ProveedorNameDto;

public interface IProveedor {
	List<ProveedorDto> getAll();
	ProveedorNameDto getById(Long id);
	ProveedorDto create(ProveedorDto dto);
	ProveedorDto update(ProveedorDto dto);
	void fieldsUpdate(Proveedor destino, ProveedorDto origen);
	void delete(Long id);
}
