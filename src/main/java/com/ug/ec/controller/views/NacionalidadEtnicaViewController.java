package com.ug.ec.controller.views;

import com.ug.ec.dto.nacionalidad_etnica.NacionalidadEtnicaDto;
import com.ug.ec.service.NacionalidadEtnicaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/nacionalidades_etnicas")
public class NacionalidadEtnicaViewController {
    @Autowired
    private NacionalidadEtnicaService nacionalidadEtnicaService;

    @GetMapping("/formNacionalidades")
    public String NacionalidadesForm(Model model) {
        model.addAttribute("tipo", "formnacionalidades");
        model.addAttribute("title", "Formulario Nacionalidades etnicas");
        model.addAttribute("headerTitle", "Gestionar Nacionalidades etnicas");
        model.addAttribute("content", "Nacionalidades/formNacionalidades :: content");
        return "layout";
    }

    @GetMapping("/listnacionalidades")
    public String getAllNacionalidadesEtnicas(Model model) {
        // Cabeceras de la tabla establecimiento
        model.addAttribute("tipo", "nacionalidadeslist");
        model.addAttribute("title", "Nacionalidades");
        model.addAttribute("headerTitle", "Consultar Nacionalidades Etnicas");
        List<String> headers = List.of("ID", "nombreNacionalidadEtnica", "Estado","pueblo");

        List<NacionalidadEtnicaDto> nacionalidades_etnicas = nacionalidadEtnicaService.getAll();

        model.addAttribute("headers", headers);
        model.addAttribute("rows", nacionalidades_etnicas);

        return "layout";

    }

//    @PostMapping(value = "/form")
//    public String createPersona(@ModelAttribute PersonaDto personaDto, Model model) {
//        ResponseEntity<PersonaDto> response = personaController.createPersona(personaDto);
//
//        PersonaDto persona = response.getBody();
//
//        model.addAttribute("persona", persona);
//
//        return "redirect:/personas/list";
//
//    }


}
