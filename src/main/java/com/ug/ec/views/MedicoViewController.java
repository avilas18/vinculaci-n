package com.ug.ec.views;

import com.ug.ec.pojos.medico.MedicoDto;
import com.ug.ec.service.MedicoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/medicos")
public class MedicoViewController {
    @Autowired
    private MedicoService clientService;

    @GetMapping("/formMedico")
    public String formMedico(Model model) {
        model.addAttribute("tipo", "formmedico");
        model.addAttribute("title", "Formulario de Medicos");
        model.addAttribute("headerTitle", "Gestionar Medicos");
        model.addAttribute("content", "medico/formMedico :: content");
        return "layout";
    }

    @GetMapping("/listMedico")
    public String getAllMedicos(Model model) {
        // Cabeceras de la tabla de Medicos
        model.addAttribute("tipo", "medicolist");
        model.addAttribute("title", "Medicos");
        model.addAttribute("headerTitle", "Consultar Medicos");
        List<String> headers = List.of("ID", "Especialidad", "Fecha creación","Fecha modificación", "firma", "Sello");

        List<MedicoDto> medicos = clientService.getAll();

        model.addAttribute("headers", headers);
        model.addAttribute("rows", medicos);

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

    @GetMapping("/calendarioMedico")
    public String calendarioMedicos(Model model) {
        model.addAttribute("tipo", "calendariomedico");
        model.addAttribute("title", "Calendario de Médicos");
        model.addAttribute("headerTitle", "Horarios Disponibles");
        model.addAttribute("content", "medico/calendarioMedico :: content");
        return "layout";
    }

}
