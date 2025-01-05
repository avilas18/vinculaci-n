package com.ug.ec.controller.views;

import com.ug.ec.controller.apis.CitamedicaController;
import com.ug.ec.dto.CitaMedicaDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/citamedica")
public class CitamedicaViewController {
    @Autowired
    private CitamedicaController citamedicaController;


    @GetMapping("/listCitaMedica")
    public String getAllcitamedica(Model model) {
        // Cabeceras de la tabla establecimiento
        model.addAttribute("tipo", "citamedicalist");
        model.addAttribute("title", "Cita medica");
        model.addAttribute("headerTitle", "Consultar Cita medica");
        List<String> headers = List.of("ID", "Fecha de cita", "motivoConsulta");

        ResponseEntity<List<CitaMedicaDto>> response = citamedicaController.getAllcitamedica();
        List<CitaMedicaDto> citamedicas = response.getBody();
        List<CitaMedicaDto> personasValue = new ArrayList<>();


        model.addAttribute("headers", headers);
        model.addAttribute("rows", citamedicas);

        return "layout";

    }
}