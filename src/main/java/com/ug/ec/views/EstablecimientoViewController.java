package com.ug.ec.views;


import com.ug.ec.pojos.establecimiento.*;
import com.ug.ec.service.EstablecimientoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/establecimientos")
public class EstablecimientoViewController {
    @Autowired
    private EstablecimientoService clientService;

    @GetMapping("/formEstablecimiento")
    public String formEstablecimiento(Model model) {
        model.addAttribute("tipo", "formestablecimiento");
        model.addAttribute("title", "Formulario Establecimiento");
        model.addAttribute("headerTitle", "Gestionar Establecimiento");
        model.addAttribute("content", "establecimiento/formEstablecimiento :: content");
        return "layout";
    }

    @PostMapping("/guardar")
    public String create(@ModelAttribute EstablecimientoSaveDTO establecimientoSaveDTO)   {
        clientService.create(establecimientoSaveDTO);
        return "redirect:/establecimientos/listestablecimiento";
    }

    @GetMapping("/listestablecimiento")
    public String getAll(Model model) {
        // Cabeceras de la tabla establecimiento
        model.addAttribute("tipo", "establecimientolist");
        model.addAttribute("title", "Establecimiento");
        model.addAttribute("headerTitle", "Consultar Establecimiento");

        List<String> headers = List.of("ID", "Institución", "Establecimiento", "Fecha de Creacion", "Código único", "estado");

        List<EstablecimientoDTO> establecimientos = clientService.getAll();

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