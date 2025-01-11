package com.ug.ec.controller.form;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
@Controller
public class PuebloFormController {
    @GetMapping("/pueblo/formPueblo")
    public String formPueblo(Model model) {
        model.addAttribute("tipo", "formpueblo");
        model.addAttribute("title", "Formulario Pueblo");
        model.addAttribute("headerTitle", "Gestionar Pueblo");
        model.addAttribute("content", "pueblo/formPueblo :: content");
        return "layout";
    }
}
