package com.ug.ec.controller.form;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ParroquiaFormController {
    @GetMapping("/parroquia/formParroquia")
    public String ParroquiaForm(Model model) {
        model.addAttribute("tipo", "formparroquia");
        model.addAttribute("title", "Formulario Parroquia");
        model.addAttribute("headerTitle", "Gestionar Parroquias");
        model.addAttribute("content", "parroquia/formParroquia :: content");
        return "layout";
    }
}
