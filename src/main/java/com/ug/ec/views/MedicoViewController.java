package com.ug.ec.views;

import com.ug.ec.pojos.medico.*;
import com.ug.ec.service.MedicoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;
import java.util.Arrays;

@Controller
@RequestMapping("/medicos")
public class MedicoViewController {

    public static List<String> HEADER_TITLES = Arrays.asList(
            "Especialidad",
            "Medico",
            "Usuario"
    );

    public static List<String> KEYS = Arrays.asList(
            "especialidad",
            "persona",
            "usuario"
    );

    @Autowired
    private MedicoService clientService;

    @GetMapping("/formMedico")
    public String formMedico(Model model) {
        model.addAttribute("tipo", "formmedico");
        model.addAttribute("title", "Formulario de Medicos");
        model.addAttribute("headerTitle", "Gestionar Medicos");
        model.addAttribute("content", "medico/formMedico :: content");
        return "layout/layout";
    }

    @GetMapping("/listMedico")
    public String getAllMedicos(Model model) {
        // Cabeceras de la tabla de Medicos
        model.addAttribute("tipo", "medicolist");
        model.addAttribute("title", "Medicos");
        model.addAttribute("headerTitle", "Consultar Medicos");
        List<String> headers = List.of("Cedula","Médico", "Usuario",  "Especialidad", "Firma", "Sello");

        List<MedicoDTO> medicos = clientService.getAll();

        model.addAttribute("headers", headers);
        model.addAttribute("rows", medicos);

        return "layout/layout";
    }

    @GetMapping
    public String page(Model model) {
        model.addAttribute("title", "Medicos");
        model.addAttribute("activePage", "medico-page");

        model.addAttribute("headerTitles", HEADER_TITLES);
        model.addAttribute("keys", KEYS);
        model.addAttribute("link", "/form");

        model.addAttribute("items", clientService.getAll());

        return "pages/medicos/medico-page";
    }

    @GetMapping("/form")
    public String form(Model model) {
        return "pages/medicos/form/medico-form";
    }


    @GetMapping("/calendarioMedico")
    public String calendarioMedicos(Model model) {
        model.addAttribute("tipo", "calendariomedico");
        model.addAttribute("title", "Calendario de Médicos");
        model.addAttribute("headerTitle", "Horarios Disponibles");
        model.addAttribute("content", "medico/calendarioMedico :: content");
        return "layout/layout";
    }

}