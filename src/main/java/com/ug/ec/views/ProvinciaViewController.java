package com.ug.ec.views;

import com.ug.ec.pojos.provincia.*;
import com.ug.ec.service.ProvinciaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/provincias")
public class ProvinciaViewController {
    @Autowired
    private ProvinciaService clientService;

    @GetMapping("/formProvincia")
    public String formProvincia(Model model) {
        model.addAttribute("tipo", "formprovincia");
        model.addAttribute("title", "Provincia");
        model.addAttribute("headerTitle", "Formulario Provincias");

        return "layout/layout";
    }

    @PostMapping("/guardar")
    public String createProvincia(@ModelAttribute ProvinciaSaveDTO provinciaSaveDTO){
        // Usamos el servicio para crear la provincia
        clientService.create(provinciaSaveDTO);
        return "redirect:/provincias/listprovincia";
    }

    @GetMapping("/listprovincia")
    public String getAllProveedores(Model model) {
        // Cabeceras de la tabla establecimiento
        model.addAttribute("tipo", "provinciaslist");
        model.addAttribute("title", "Provincia");
        model.addAttribute("headerTitle", "Consultar Provincia");
        List<String> headers = List.of("ID", "Estado", "Estado");


        // Llamada al servicio para obtener la lista de provincias
        List<ProvinciaDTO> provincias = clientService.getAll();  // Usamos el servicio para obtener la lista de provincias

        model.addAttribute("headers", headers);
        model.addAttribute("rows", provincias);

        return "layout/layout";
    }
}