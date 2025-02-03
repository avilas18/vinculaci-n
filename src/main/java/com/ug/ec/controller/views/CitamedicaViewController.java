package com.ug.ec.controller.views;

import com.ug.ec.controller.apis.CitaMedicaController;
import com.ug.ec.dto.PersonaDto;
import com.ug.ec.dto.CitaMedicaDto;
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
@RequestMapping("/citas_medicas")
public class CitamedicaViewController {
    @Autowired
    private CitaMedicaController citamedicaController;
    @GetMapping("/formCitaMedica")
    public String formCitaMedica(Model model) {
        model.addAttribute("tipo", "formcita");
        model.addAttribute("title", "Formulario de Cita Medica");
        model.addAttribute("headerTitle", "Gestionar Cita Medica");
        model.addAttribute("content", "/citaMedica/formCitaMedica :: content");
        return "layout";
    }

    @GetMapping("/calCitamedica")
    public String calendarioCitaMedica(Model model) {
        model.addAttribute("tipo", "calcita");
        model.addAttribute("title", "Calendario de Citas Médicas");
        model.addAttribute("headerTitle", "Gestionar Citas en el Calendario");
        model.addAttribute("content", "/citaMedica/calCitamedica :: content");
        return "layout";
    }


    @PostMapping("/guardar")
    public String createCitaMedica(@ModelAttribute CitaMedicaDto citaMedicaDto) {
        citamedicaController.createCitaMedica(citaMedicaDto);
        return "redirect:/citas_medicas/listcitamedica";
    }

    @GetMapping("/listcitamedica")
    public String getAllCitamedica(Model model) {
        // Cabeceras de la tabla establecimiento
        model.addAttribute("tipo", "citamedicalist");
        model.addAttribute("title", "Cita medica");
        model.addAttribute("headerTitle", "Consultar Cita medicas");
        List<String> headers = List.of("ID", "Fecha de cita", "Motivo de Consulta","Estado");

        ResponseEntity<List<CitaMedicaDto>> response = citamedicaController.getAllCitasMedicas();
        List<CitaMedicaDto> citas_medicas = response.getBody();
        List<CitaMedicaDto> citamedicaValue = new ArrayList<>();


        model.addAttribute("headers", headers);
        model.addAttribute("rows", citas_medicas);

        return "layout";

    }
}