package com.ug.ec.controller.views;

import com.ug.ec.dto.persona.PersonaDto;
import com.ug.ec.exception.CustomException;
import com.ug.ec.service.PersonaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Controller
@RequestMapping("/personas")
public class PersonaViewController {

    @Autowired
    private PersonaService personaService;  // Inyectas el servicio que ahora maneja las provincias

    @GetMapping("/form")
    public String personaForm(Model model) {
        model.addAttribute("tipo", "personas");
        model.addAttribute("title", "Formulario Persona");
        model.addAttribute("headerTitle", "Gestionar Persona");
        model.addAttribute("content", "personas/form :: content");
        return "layout";
    }

    @PostMapping("/guardar")
    public String createPersona(@ModelAttribute PersonaDto personaDto) throws CustomException {
        personaService.create(personaDto);
        return "redirect:/personas/listpersona";
    }

    @GetMapping("/listpersona")
    public String getAllPersonas(Model model) {

        // Configuración de la vista
        model.addAttribute("tipo", "personaslist");
        model.addAttribute("title", "Personas");
        model.addAttribute("headerTitle", "Consultar Personas");

        // Cabeceras de la tabla
        List<String> headers = List.of("ID", "Primer Apellido", "Segundo Apellido", "Primer Nombre", "Segundo Nombre",
                "Cédula", "Teléfono", "Dirección", "Correo Electrónico");


        List<PersonaDto> personas = personaService.getAll();

        model.addAttribute("headers", headers);
        model.addAttribute("rows", personas);

        return "layout";
    }
}
