package com.ug.ec.service;

import com.ug.ec.dao.ProveedorDao;
import com.ug.ec.domain.Proveedor;
import com.ug.ec.dto.ProveedorDto;
import com.ug.ec.interfaces.IProveedor;
import com.ug.ec.mapper.ProveedorMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProveedorService implements IProveedor {
	@Autowired
	private ProveedorDao proveedorDao;

	@Autowired
	private ProveedorMapper proveedorMapper;

	@Override
	public List<ProveedorDto> getAll() {
		List<Proveedor> proveedores = proveedorDao.findAll();
		return proveedorMapper.toProveedoresDtos(proveedores);
	}

	@Override
	public ProveedorDto getById(Long id) {
		Proveedor proveedor = proveedorDao.findById(id)
				.orElseThrow(() -> new RuntimeException("Id del proveedor no encontrado"));
		return proveedorMapper.toProveedorDto(proveedor);
	}

	@Override
	public ProveedorDto create(ProveedorDto proveedorDto) {
		Proveedor proveedor = proveedorMapper.toProveedor(proveedorDto);
		Proveedor newProveedor = proveedorDao.save(proveedor);
		return proveedorMapper.toProveedorDto(newProveedor);
	}

	@Override
	public ProveedorDto update(Long id, ProveedorDto proveedorDto) {
		Proveedor proveedor = proveedorDao.findById(id)
				.orElseThrow(() -> new RuntimeException("Id del proveedor no encontrado"));

		proveedor.setNombreProveedor(proveedorDto.getNombreProveedor());
		proveedor.setRuc(proveedorDto.getRuc());
		proveedor.setDireccion(proveedorDto.getDireccion());
		proveedor.setCelular(proveedorDto.getCelular());
		proveedor.setCiudad(proveedorDto.getCiudad());
		proveedor.setCorreo(proveedorDto.getCorreo());
		proveedor.setTelefonoVendedor(proveedorDto.getTelefonoVendedor());
		proveedor.setCondicionesEntrega(proveedorDto.getCondicionesEntrega());

		Proveedor updatedProveedor = proveedorDao.save(proveedor);

		return proveedorMapper.toProveedorDto(updatedProveedor);
	}

	@Override
	public void delete(Long id) {
		if (proveedorDao.existsById(id)) {
			proveedorDao.deleteById(id);
		} else {
			throw new RuntimeException("Id del proveedor no encontrado");
		}
	}
}
