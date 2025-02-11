package com.ug.ec.controller.views;

import com.ug.ec.controller.apis.RolController;
import com.ug.ec.dto.rol.RolDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;
import java.util.ArrayList;

@Controller
@RequestMapping("/roles")
public class RolViewController {

    @Autowired
    private RolController rolController;

    @GetMapping("/formRoles")
    public String RolForm (Model model) {
        model.addAttribute("tipo", "formrol");
        model.addAttribute("title", "Formulario Rol");
        model.addAttribute("headerTitle", "Gestionar Rol");
        model.addAttribute("content", "rol/formRoles :: content");
        return "layout";
    }

    @GetMapping("/listrol")
    public String getAllRoles(Model model) {
        // Configuración de la vista
        model.addAttribute("tipo", "roleslist");
        model.addAttribute("title", "Roles");
        model.addAttribute("headerTitle", "Consultar Roles");

        // Cabeceras de la tabla
        List<String> headers = List.of("ID", "Nombre del Rol", "Descripción", "Fecha de Creación", "Fecha de Modificación");

        // Obtener datos del API
        ResponseEntity<List<RolDto>> response = rolController.getAllRoles();
        List<RolDto> roles = response.getBody();
        List<RolDto> rolesValue = new ArrayList<>();

        model.addAttribute("headers", headers);
        model.addAttribute("rows", roles);

        return "layout";
    }
}
