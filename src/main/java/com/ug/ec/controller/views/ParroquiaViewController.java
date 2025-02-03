package com.ug.ec.controller.views;

import com.ug.ec.controller.apis.ParroquiaController;
import com.ug.ec.dto.ParroquiaDto;
import com.ug.ec.dto.PersonaDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/parroquias")
public class ParroquiaViewController {
    @Autowired
    private ParroquiaController parroquiaController;

    @GetMapping("/formParroquia")
    public String ParroquiaForm(Model model) {
        model.addAttribute("tipo", "formparroquia");
        model.addAttribute("title", "Formulario Parroquia");
        model.addAttribute("headerTitle", "Gestionar Parroquias");
        model.addAttribute("content", "parroquia/formParroquia :: content");
        return "layout";
    }

    @PostMapping("/guardar")
    public String createParroquia(@ModelAttribute ParroquiaDto parroquiaDto) {
        parroquiaController.createParroquia(parroquiaDto);
        return "redirect:/parroquias/listparroquia";
    }


    @GetMapping("/listparroquia")
    public String getAllParroquias(Model model) {
        // Cabeceras de la tabla establecimiento
        model.addAttribute("tipo", "parroquialist");
        model.addAttribute("title", "Parroquia");
        model.addAttribute("headerTitle", "Consultar Parroquia");
        List<String> headers = List.of("ID", "Nombre", "Estado");

        ResponseEntity<List<ParroquiaDto>> response = parroquiaController.getAllParroquias();
        List<ParroquiaDto> parroquias = response.getBody();
        List<ParroquiaDto> personasValue = new ArrayList<>();


        model.addAttribute("headers", headers);
        model.addAttribute("rows", parroquias);

        return "layout";

    }
}