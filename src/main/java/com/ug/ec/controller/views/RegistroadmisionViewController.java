package com.ug.ec.controller.views;

import com.ug.ec.controller.apis.RegistroAdmisionController;
import com.ug.ec.dto.registro_admision.RegistroAdmisionDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;
import java.util.ArrayList;

@Controller
@RequestMapping("/registros_admision")
public class RegistroadmisionViewController {

    @Autowired
    private RegistroAdmisionController registroAdmisionController;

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
        ResponseEntity<List<RegistroAdmisionDto>> response = registroAdmisionController.getAllRegistros();
        List<RegistroAdmisionDto> registros_admision = response.getBody();
        List<RegistroAdmisionDto> registros_admisionValue = new ArrayList<>();

        model.addAttribute("headers", headers);
        model.addAttribute("rows", registros_admision);

        return "layout";
    }
}
