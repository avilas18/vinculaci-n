package com.ug.ec.controller.views;

import com.ug.ec.controller.apis.EstablecimientoController;
import com.ug.ec.controller.apis.NacionalidadEtnicaController;
import com.ug.ec.dto.EstablecimientoDto;
import com.ug.ec.dto.NacionalidadEtnicaDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/nacionalidades_etnicas")
public class NacionalidadEtnicaViewController {
    @Autowired
    private NacionalidadEtnicaController nacionalidadEtnicaController;

    @GetMapping("/listnacionalidades")
    public String getAllNacionalidadesEtnicas(Model model) {
        // Cabeceras de la tabla establecimiento
        model.addAttribute("tipo", "nacionalidadeslist");
        model.addAttribute("title", "Nacionalidades");
        model.addAttribute("headerTitle", "Consultar Nacionalidades Etnicas");
        List<String> headers = List.of("ID", "nombreNacionalidadEtnica", "Estado","pueblo");

        ResponseEntity<List<NacionalidadEtnicaDto>> response = nacionalidadEtnicaController.getAllNacionalidadesEtnicas();
        List<NacionalidadEtnicaDto> nacionalidades_etnicas = response.getBody();
        List<NacionalidadEtnicaDto> personasValue = new ArrayList<>();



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
