package com.ug.ec.controller.views;

import com.ug.ec.controller.apis.PersonaController;
import com.ug.ec.dto.PersonaDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;
import java.util.ArrayList;

@Controller
@RequestMapping("/personas")
public class PersonaViewController {

    @Autowired
    private PersonaController personaController;

    @GetMapping("/form")
    public String personaForm(Model model) {
        model.addAttribute("tipo", "personas");
        model.addAttribute("title", "Formulario Persona");
        model.addAttribute("headerTitle", "Gestionar Persona");
        model.addAttribute("content", "personas/form :: content");
        return "layout";
    }

    @PostMapping("/guardar")
    public String createPersona(@ModelAttribute PersonaDto personaDto) {
        personaController.createPersona(personaDto);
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
                "Cédula", "Estado", "Teléfono", "Dirección", "Correo Electrónico");

        // Obtener datos del API
        ResponseEntity<List<PersonaDto>> response = personaController.getAllPersonas();
        List<PersonaDto> personas = response.getBody();
        List<PersonaDto> personasValue = new ArrayList<>();

        model.addAttribute("headers", headers);
        model.addAttribute("rows", personas);

        return "layout";
    }
}
