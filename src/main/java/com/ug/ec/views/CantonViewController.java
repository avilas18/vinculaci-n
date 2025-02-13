package com.ug.ec.views;

import com.ug.ec.pojos.canton.CantonDto;
import com.ug.ec.service.CantonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/cantones")
public class CantonViewController {

    @Autowired
    private CantonService clientService;

    @GetMapping("/formCanton")
    public String cantonForm(Model model) {
        model.addAttribute("tipo", "formcanton");
        model.addAttribute("title", "Formulario Canton");
        model.addAttribute("headerTitle", "Gestionar Cantones");
        model.addAttribute("content", "canton/formCanton :: content");
        return "layout";
    }

    @PostMapping("/guardar")
    public String createCanton(@ModelAttribute CantonDto cantonDto) {
        clientService.create(cantonDto);
        return "redirect:/cantones/listcanton";
    }


    @GetMapping("/listcanton")
    public String getAllCantones(Model model) {
        // Cabeceras de la tabla cantón
        model.addAttribute("tipo", "cantonlist");
        model.addAttribute("title", "Cantón");
        model.addAttribute("headerTitle", "Consultar Cantón");
        List<String> headers = List.of("ID", "Nombre del Cantón", "Estado", "Provincia");

        List<CantonDto> cantones = clientService.getAll();

        model.addAttribute("headers", headers);
        model.addAttribute("rows", cantones);

        return "layout";
    }
}