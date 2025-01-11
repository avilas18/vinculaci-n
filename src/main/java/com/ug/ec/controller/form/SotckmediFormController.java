package com.ug.ec.controller.form;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class SotckmediFormController {
    @GetMapping("/StockMedi/formStockMedicamento")
    public String StockMedicamentoForm(Model model) {
        model.addAttribute("tipo", "formstockmedicamento");
        model.addAttribute("title", "Formulario Stock Medicamento");
        model.addAttribute("headerTitle", "Gestionar Stock Medicamento");
        model.addAttribute("content", "StockMedi/formStockMedicamento :: content");
        return "layout";
    }
}
