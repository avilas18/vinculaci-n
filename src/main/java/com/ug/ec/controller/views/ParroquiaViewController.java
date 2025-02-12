package com.ug.ec.controller.views;

import com.ug.ec.dto.parroquia.ParroquiaDto;
import com.ug.ec.service.ParroquiaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/parroquias")
public class ParroquiaViewController {
    @Autowired
    private ParroquiaService parroquiaService;

    @GetMapping("/formParroquia")
    public String ParroquiaForm(Model model) {
        model.addAttribute("tipo", "formparroquia");
        model.addAttribute("title", "Formulario Parroquia");
        model.addAttribute("headerTitle", "Gestionar Parroquias");
        model.addAttribute("content", "parroquia/formParroquia :: content");
        return "layout";
    }

    @GetMapping("/listparroquia")
    public String getAllParroquias(Model model) {
        // Cabeceras de la tabla establecimiento
        model.addAttribute("tipo", "parroquialist");
        model.addAttribute("title", "Parroquia");
        model.addAttribute("headerTitle", "Consultar Parroquia");
        List<String> headers = List.of("ID", "Nombre", "Canton");

        List<ParroquiaDto> parroquias = parroquiaService.getAll();


        model.addAttribute("headers", headers);
        model.addAttribute("rows", parroquias);

        return "layout";

    }
}