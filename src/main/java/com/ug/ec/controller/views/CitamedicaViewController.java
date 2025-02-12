package com.ug.ec.controller.views;

import com.ug.ec.dto.cita_medica.CitaMedicaDto;
import com.ug.ec.exception.CustomException;
import com.ug.ec.service.CitaMedicaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/citas_medicas")
public class CitamedicaViewController {

    @Autowired
    private CitaMedicaService citaMedicaService;

    @GetMapping("/formCitaMedica")
    public String formCitaMedica(Model model) {
        model.addAttribute("tipo", "formcita");
        model.addAttribute("title", "Formulario de Cita Medica");
        model.addAttribute("headerTitle", "Gestionar Cita Medica");
        model.addAttribute("content", "/citaMedica/formCitaMedica :: content");
        return "layout";
    }

    @PostMapping("/guardar")
    public String createCitamedica(@ModelAttribute CitaMedicaDto citaMedicaDto) throws CustomException {
        citaMedicaService.create(citaMedicaDto);

        return "redirect:/citas_medicas/listcitamedica";
    }

    @GetMapping("/listcitamedica")
    public String getAllCitamedica(Model model) {
        // Configuración de la vista
        model.addAttribute("tipo", "citamedicalist");
        model.addAttribute("title", "Cita Médica");
        model.addAttribute("headerTitle", "Consultar Citas Médicas");

        // Cabeceras de la tabla
        List<String> headers = List.of("ID", "Fecha de Cita", "Motivo de Consulta", "Estado");

        List<CitaMedicaDto> citasMedicas = citaMedicaService.getAll();

        model.addAttribute("headers", headers);
        model.addAttribute("rows", citasMedicas);

        return "layout";
    }
}