package com.ug.ec.controller.views;


import com.ug.ec.controller.apis.CantonController;
import com.ug.ec.dto.canton.CantonDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/cantones")
public class CantonViewController {

    @Autowired
    private CantonController cantonController;

    @GetMapping("/formCanton")
    public String cantonForm(Model model) {
        model.addAttribute("tipo", "formcanton");
        model.addAttribute("title", "Formulario Canton");
        model.addAttribute("headerTitle", "Gestionar Cantones");
        model.addAttribute("content", "canton/formCanton :: content");
        return "layout";
    }

    @GetMapping("/listcanton")
    public String getAllCantones(Model model) {
        // Cabeceras de la tabla cantón
        model.addAttribute("tipo", "cantonlist");
        model.addAttribute("title", "Cantón");
        model.addAttribute("headerTitle", "Consultar Cantón");
        List<String> headers = List.of("ID", "Nombre del Cantón", "Estado", "Provincia");

        ResponseEntity<List<CantonDto>> response = cantonController.getAllCantones();
        List<CantonDto> cantones = response.getBody();

        model.addAttribute("headers", headers);
        model.addAttribute("rows", cantones);

        return "layout";
    }
}