package com.ug.ec.controller.views;

import com.ug.ec.controller.apis.PacienteController;
import com.ug.ec.dto.paciente.PacienteDto;
import com.ug.ec.dto.paciente.PacienteSaveDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/paciente")
public class PacienteViewController {
    @Autowired
    private PacienteController pacienteController;

    @GetMapping("/list")
    public String showPacienteList() {
        return "listaPacientes"; // Thymeleaf buscará "listaPacientes.html" en templates
    }

    @PostMapping(value = "/form")
    public String createPaciente(@ModelAttribute PacienteSaveDto personaSaveDto, Model model) {
        ResponseEntity<PacienteDto> response = pacienteController.createPaciente(personaSaveDto);

        PacienteDto paciente = response.getBody();

        model.addAttribute("persona", paciente);

        return "redirect:/personas/list";

    }

}
