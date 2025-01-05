package com.ug.ec.controller.views;

import com.ug.ec.controller.apis.ParroquiaController;
import com.ug.ec.dto.ParroquiaDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/parroquias")
public class ParroquiaViewController {
    @Autowired
    private ParroquiaController parroquiaController;


    @GetMapping("/listparroquia")
    public String parroquiaController(Model model) {
        // Cabeceras de la tabla establecimiento
        model.addAttribute("tipo", "citamedicalist");
        model.addAttribute("title", "Cita Medica");
        model.addAttribute("headerTitle", "Consultar Parroquia");
        List<String> headers = List.of("ID", "Nombre", "Canton");

        ResponseEntity<List<ParroquiaDto>> response = parroquiaController.getAllParroquias();
        List<ParroquiaDto> parroquias = response.getBody();
        List<ParroquiaDto> personasValue = new ArrayList<>();


        model.addAttribute("headers", headers);
        model.addAttribute("rows", parroquias);

        return "layout";

    }
}