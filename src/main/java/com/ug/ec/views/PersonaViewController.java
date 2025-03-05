package com.ug.ec.views;

import com.ug.ec.pojos.persona.*;
import com.ug.ec.service.PersonaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/personas")
public class PersonaViewController {

    @Autowired
    private PersonaService clientService;  // Inyectas el servicio que ahora maneja las provincias

    @GetMapping("/form")
    public String personaForm(Model model) {
        model.addAttribute("tipo", "personas");
        model.addAttribute("title", "Formulario Persona");
//        model.addAttribute("headerTitle", "Gestionar Persona");
        model.addAttribute("content", "personas/form :: content");
        return "layout";
    }

    @PostMapping("/guardar")
    public String createPersona(@ModelAttribute PersonaSaveDTO personaSaveDTO) {
        clientService.create(personaSaveDTO);
        return "redirect:/personas/listpersona";
    }

    @PostMapping("/buscar")
    public String buscarPersona(@ModelAttribute("id") Long id, Model model) {
        PersonaDTO persona = clientService.getById(id);

        if (persona == null) {
            model.addAttribute("mensaje", "No se encontró la persona con la cédula: " + id);
            return "personas/form"; // Vuelve al formulario sin datos
        }

        model.addAttribute("persona", persona); // Agrega los datos encontrados al modelo
        return "personas/form"; // Vuelve a cargar la vista del formulario con los datos
    }

    @GetMapping("/listpersona")
    public String getAllPersonas(Model model) {

        // Configuración de la vista
        model.addAttribute("tipo", "personaslist");
        model.addAttribute("title", "Personas");
        model.addAttribute("headerTitle", "Consultar Personas");

        // Cabeceras de la tabla
        List<String> headers = List.of("ID", "Primer Apellido", "Segundo Apellido", "Primer Nombre", "Segundo Nombre",
                "Cédula", "Teléfono", "Dirección", "Correo Electrónico", "Estado");


        List<PersonaDTO> personas = clientService.getAll();

        model.addAttribute("headers", headers);
        model.addAttribute("rows", personas);

        return "layout";
    }
}
