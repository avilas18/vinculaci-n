package com.ug.ec.controller.thymeleaf;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/paciente")
public class PacienteThController {

    @GetMapping("/list")
    public String showPacienteList() {
        return "listaPacientes"; // Thymeleaf buscará "listaPacientes.html" en templates
    }

}
