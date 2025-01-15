package com.ug.ec.controller.views;

import com.ug.ec.controller.apis.EstablecimientoController;
import com.ug.ec.dto.EstablecimientoDto;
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
@RequestMapping("/establecimientos")
public class EstablecimientoViewController {
    @Autowired
    private EstablecimientoController establecimientoController;

    @GetMapping("/formEstablecimiento")
    public String formEstablecimiento(Model model) {
        model.addAttribute("tipo", "formestablecimiento");
        model.addAttribute("title", "Formulario Establecimiento");
        model.addAttribute("headerTitle", "Gestionar Establecimiento");
        model.addAttribute("content", "establecimiento/formEstablecimiento :: content");
        return "layout";
    }

    @PostMapping("/guardar")
    public String create(@ModelAttribute EstablecimientoDto establecimientoDto) {
        establecimientoController.create(establecimientoDto);
        return "redirect:/establecimientos/listestablecimiento";
    }

    @GetMapping("/listestablecimiento")
    public String getAll(Model model) {
        // Cabeceras de la tabla establecimiento
        model.addAttribute("tipo", "establecimientolist");
        model.addAttribute("title", "Establecimiento");
        model.addAttribute("headerTitle", "Consultar Establecimiento");
        List<String> headers = List.of("ID", "Institución", "Establecimiento","Código único", "fecha creación", "estado");

        ResponseEntity<List<EstablecimientoDto>> response = establecimientoController.getAll();
        List<EstablecimientoDto> establecimientos = response.getBody();
        List<EstablecimientoDto> personasValue = new ArrayList<>();



        model.addAttribute("headers", headers);
        model.addAttribute("rows", establecimientos);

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
