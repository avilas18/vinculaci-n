package com.ug.ec.service;

import java.util.List;
import java.util.Optional;

import com.ug.ec.dao.ProveedorDao;
import com.ug.ec.domain.Proveedor;
import com.ug.ec.dto.proveedor.ProveedorDto;
import com.ug.ec.dto.proveedor.ProveedorNameDto;
import com.ug.ec.exception.CustomRuntimeException;
import com.ug.ec.interfaces.IProveedor;
import com.ug.ec.mapper.ProveedorMapper;
import com.ug.ec.config.ApiUrlsConfig;  // Importar la clase de configuración
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

@Service
public class ProveedorService implements IProveedor {
	@Autowired
	private ProveedorDao proveedorDao;

	@Autowired
	private ProveedorMapper proveedorMapper;

	@Autowired
	private RestTemplate restTemplate;  // Inyección de RestTemplate

	@Override
	public List<ProveedorDto> getAll() {
		try {
			List<Proveedor> proveedores = proveedorDao.findAll();
			return proveedorMapper.toDtos(proveedores);

		} catch (RuntimeException e) {
			throw new CustomRuntimeException(
					e.getMessage(),
					HttpStatus.INTERNAL_SERVER_ERROR,
					"500"
			);
		}
	}

	@Override
	public ProveedorNameDto getById(Long id) {
		Proveedor proveedor = proveedorDao.findById(id)
				.orElseThrow(() -> new CustomRuntimeException(
						"Registro no encontrado",
						HttpStatus.NOT_FOUND,
						"404"
				));

		return proveedorMapper.toSearchDto(proveedor);
	}

	@Override
	@Transactional
	public ProveedorDto create(ProveedorDto dto) {
		Proveedor proveedor = proveedorMapper.toEntity(dto);
		Proveedor newProveedor = proveedorDao.save(proveedor);
		return proveedorMapper.toDto(newProveedor);
	}

	@Override
	@Transactional
	public ProveedorDto update(ProveedorDto dto) {
		Proveedor proveedorSearch = proveedorDao.findById(dto.getId())
				.orElseThrow(() -> new CustomRuntimeException(
						"Registro no encontrado",
						HttpStatus.NOT_FOUND,
						"404"
				));

		Proveedor beforeUpdate = new Proveedor();
		BeanUtils.copyProperties(proveedorSearch, beforeUpdate);

		fieldsUpdate(proveedorSearch, dto);

		if (!proveedorSearch.equals(beforeUpdate)) {
			Proveedor proveedorUpdate = proveedorDao.save(proveedorSearch);
			return proveedorMapper.toDto(proveedorUpdate);
		}

		return proveedorMapper.toDto(proveedorSearch);
	}

	@Override
	public void fieldsUpdate(Proveedor destino, ProveedorDto origen) {
		Optional.ofNullable(origen.getDireccion()).ifPresent(destino::setDireccion);
		Optional.ofNullable(origen.getRuc()).ifPresent(destino::setRuc);
		Optional.ofNullable(origen.getCorreo()).ifPresent(destino::setCorreo);
		Optional.ofNullable(origen.getNombreProveedor()).ifPresent(destino::setNombreProveedor);
		Optional.ofNullable(origen.getCelular()).ifPresent(destino::setCelular);
		Optional.ofNullable(origen.getCondicionesEntrega()).ifPresent(destino::setCondicionesEntrega);
		Optional.ofNullable(origen.getTelefonoVendedor()).ifPresent(destino::setTelefonoVendedor);
	}

	@Override
	public void delete(Long id) {
		Proveedor proveedor = proveedorDao.findById(id)
				.orElseThrow(() -> new CustomRuntimeException(
						"Registro no encontrado",
						HttpStatus.NOT_FOUND,
						"404"
				));

		proveedorDao.delete(proveedor);
	}

	// Nuevo método para obtener los proveedores desde una API externa
	public List<ProveedorDto> getProveedoresFromApi() {
		try {
			String url = ApiUrlsConfig.API_PROVEEDORES_URL;  // Acceder a la URL desde la configuración
			return restTemplate.getForObject(url, List.class);
		} catch (Exception e) {
			throw new CustomRuntimeException(
					"Error al obtener los proveedores desde la API externa",
					HttpStatus.INTERNAL_SERVER_ERROR,
					"500"
			);
		}
	}
}
