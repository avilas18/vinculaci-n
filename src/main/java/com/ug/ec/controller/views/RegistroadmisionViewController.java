package com.ug.ec.controller.views;

import com.ug.ec.dto.registro_admision.RegistroAdmisionDto;
import com.ug.ec.service.RegistroAdmisionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/registros_admision")
public class RegistroadmisionViewController {

    @Autowired
    private RegistroAdmisionService registroAdmisionService;

    @GetMapping("/formRegistroadmision")
    public String formReceta(Model model) {
        model.addAttribute("tipo", "formregistroadmision");
        model.addAttribute("title", "Formulario de Registro Admision");
        model.addAttribute("headerTitle", "Gestionar Registro Admision");
        model.addAttribute("content", "/registroAdmision/formRegistroadmision:: content");
        return "layout";
    }

    @GetMapping("/listregistroadmision")
    public String getAllRegistros(Model model) {
        // Configuración de la vista
        model.addAttribute("tipo", "registroadmisionlist");
        model.addAttribute("title", "Registro Admision");
        model.addAttribute("headerTitle", "Consultar Registro Admision");

        // Cabeceras de la tabla
        List<String> headers = List.of("ID", "ID Usuario", "ID Establecimiento","Fecha Admision", "Observaciones");

        // Obtener datos del API
        List<RegistroAdmisionDto> registros_admision = registroAdmisionService.getAll();

        model.addAttribute("headers", headers);
        model.addAttribute("rows", registros_admision);

        return "layout";
    }
}
