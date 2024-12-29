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

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/personas")
public class PersonaViewController {
    @Autowired
    private PersonaController personaController;


    @GetMapping("/list")
    public String getAllPersonas(Model model) {
        // Cabeceras de la tabla
        model.addAttribute("tipo", "personalist");
        model.addAttribute("title", "Persoan");
        model.addAttribute("headerTitle", "Consultar Persona");
        List<String> headers = List.of("ID", "Nombre", "Apellido", "Email");

        ResponseEntity<List<PersonaDto>> response = personaController.getAllPersonas();
        List<PersonaDto> personas = response.getBody();
        List<PersonaDto> personasValue = new ArrayList<>();



        model.addAttribute("headers", headers);
        model.addAttribute("rows", personas);

        return "layout";

    }

    @PostMapping(value = "/form")
    public String createPersona(@ModelAttribute PersonaDto personaDto, Model model) {
        ResponseEntity<PersonaDto> response = personaController.createPersona(personaDto);

        PersonaDto persona = response.getBody();

        model.addAttribute("persona", persona);

        return "redirect:/personas/list";

    }


}
