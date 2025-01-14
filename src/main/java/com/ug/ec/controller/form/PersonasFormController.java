package com.ug.ec.controller.form;

import com.ug.ec.controller.apis.PersonaController;
import com.ug.ec.dto.PersonaDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class PersonasFormController {
    @Autowired
    private PersonaController personaController;

    @GetMapping("/personas/form")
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

}
