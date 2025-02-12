package com.ug.ec.controller.views;

import com.ug.ec.controller.apis.CitaMedicaController;
import com.ug.ec.dto.persona.PersonaDto;
import com.ug.ec.dto.cita_medica.CitaMedicaDto;
import com.ug.ec.exception.CustomException;
import com.ug.ec.service.CitaMedicaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BeanPropertyBindingResult;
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
    private CitaMedicaController citaMedicaController; // Se usa el controlador API

    @GetMapping("/formCitaMedica")
    public String formCitaMedica(Model model) {
        model.addAttribute("tipo", "formcita");
        model.addAttribute("title", "Formulario de Cita Medica");
        model.addAttribute("headerTitle", "Gestionar Cita Medica");
        model.addAttribute("content", "/citaMedica/formCitaMedica :: content");
        return "layout";
    }

    @PostMapping("/guardar")
    public String createCitaMedica(@ModelAttribute CitaMedicaDto citaMedicaDto) throws CustomException, CustomException {
        // Llamamos al API en vez del servicio
        citaMedicaController.createCitaMedica(citaMedicaDto, new BeanPropertyBindingResult(citaMedicaDto, "citaMedicaDto"));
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

        // Obtener datos desde el API
        ResponseEntity<List<CitaMedicaDto>> responseEntity = citaMedicaController.getAllCitasMedicas();
        List<CitaMedicaDto> citasMedicas = responseEntity.getBody();

        model.addAttribute("headers", headers);
        model.addAttribute("rows", citasMedicas);

        return "layout";
    }
}