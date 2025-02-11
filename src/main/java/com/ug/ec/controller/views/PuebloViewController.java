package com.ug.ec.controller.views;

import com.ug.ec.controller.apis.PuebloController;
import com.ug.ec.dto.provincia.ProvinciaDto;
import com.ug.ec.service.PuebloService;
import com.ug.ec.dto.pueblo.PuebloDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;
import java.util.ArrayList;

@Controller
@RequestMapping("/pueblos")
public class PuebloViewController {

    @Autowired
    private PuebloService puebloService;

    @GetMapping("/formPueblo")
    public String formPueblo(Model model) {
        model.addAttribute("tipo", "formpueblo");
        model.addAttribute("title", "Formulario Pueblo");
        model.addAttribute("headerTitle", "Gestionar Pueblo");
        model.addAttribute("content", "pueblo/formPueblo :: content");
        return "layout";
    }
    @PostMapping("/guardar")
    public String createPueblo(@ModelAttribute PuebloDto puebloDto) {
        puebloService.create(puebloDto);
        return "redirect:/pueblos/listpueblo";
    }


    @GetMapping("/listpueblo")
    public String getAllPueblos(Model model) {
        // Configuración de la vista
        model.addAttribute("tipo", "puebloslist");
        model.addAttribute("title", "Pueblos");
        model.addAttribute("headerTitle", "Consultar Pueblos");

        // Cabeceras de la tabla
        List<String> headers = List.of("ID", "Nombre del Pueblo");

        // Obtener datos del API
        List<PuebloDto> pueblos = puebloService.getAll();



        List<PuebloDto> pueblosValue = new ArrayList<>();

        model.addAttribute("headers", headers);
        model.addAttribute("rows", pueblos);

        return "layout";
    }
}

