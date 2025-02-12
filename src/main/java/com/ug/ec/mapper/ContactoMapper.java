package com.ug.ec.mapper;

import com.ug.ec.domain.Contacto;
import com.ug.ec.dto.contacto.ContactoCreateDto;
import com.ug.ec.dto.contacto.ContactoDto;
import com.ug.ec.dto.contacto.ContactoSearchDto;
import com.ug.ec.dto.contacto.ContactoUpdateDto;
import org.modelmapper.ModelMapper;
import org.modelmapper.PropertyMap;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class ContactoMapper {
    private final ModelMapper mapper = new ModelMapper();

    public ContactoMapper() {
        this.customContactoCreate();
        this.customContactoSearchDto();
    }

    private void customContactoSearchDto() {
        mapper.addMappings(new PropertyMap<Contacto, ContactoSearchDto>() {
            @Override
            protected void configure() {
                map(source.getPaciente().getPersona().getPrimerNombre(), destination.getPaciente().getNombre());
                map(source.getPaciente().getPersona().getPrimerApellido(), destination.getPaciente().getPrimerApellido());
                map(source.getPaciente().getPersona().getSegundoApellido(), destination.getPaciente().getSegundoApellido());
                map(source.getPersona().getPrimerNombre(), destination.getPersona().getPrimerNombre());
                map(source.getPersona().getPrimerApellido(), destination.getPersona().getPrimerApellido());
                map(source.getPersona().getSegundoApellido(), destination.getPersona().getSegundoApellido());
            }
        });
    }

    private void customContactoCreate() {
        mapper.addMappings(new PropertyMap<ContactoCreateDto, Contacto>() {
            @Override
            protected void configure() {
                map(source.getPaciente(), destination.getPaciente().getId());
                map(source.getPersona(), destination.getPersona().getId());
            }
        });
    }

    public List<ContactoDto> toDtos(List<Contacto> contactos) {
        return contactos.stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }
    public ContactoDto toDto(Contacto contacto) {
        return mapper.map(contacto, ContactoDto.class);
    }
    public ContactoSearchDto toSearchDto(Contacto contacto) {
        return mapper.map(contacto, ContactoSearchDto.class);
    }

    public Contacto toEntity(ContactoDto dto) {
        return mapper.map(dto, Contacto.class);
    }
    public Contacto toEntity(ContactoCreateDto dto) {
        return mapper.map(dto, Contacto.class);
    }
    public Contacto toEntity(ContactoUpdateDto dto) {
        return mapper.map(dto, Contacto.class);
    }

}
