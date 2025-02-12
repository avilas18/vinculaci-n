package com.ug.ec.controller.views;

import com.ug.ec.dto.provincia.ProvinciaDto;
import com.ug.ec.exception.CustomException;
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
    private ProvinciaService provinciaService;  // Inyectas el servicio que ahora maneja las provincias

    @GetMapping("/formProvincia")
    public String formProvincia(Model model) {
        model.addAttribute("tipo", "formprovincia");
        model.addAttribute("title", "Formulario Provincia");
        model.addAttribute("headerTitle", "Gestionar Localidad");
        model.addAttribute("content", "provincia/formProvincia :: content");
        return "layout";
    }

    @PostMapping("/guardar")
    public String createProvincia(@ModelAttribute ProvinciaDto provinciaDto){
        // Usamos el servicio para crear la provincia
        provinciaService.create(provinciaDto);
        return "redirect:/provincias/listprovincia";
    }

    @GetMapping("/listprovincia")
    public String getAllProvincias(Model model) {
        model.addAttribute("tipo", "provinciaslist");
        model.addAttribute("title", "Provincias");
        model.addAttribute("headerTitle", "Consultar Provincias");

        // Cabeceras de la tabla
        List<String> headers = List.of("ID", "Nombre de la Provincia");

        // Llamada al servicio para obtener la lista de provincias
        List<ProvinciaDto> provincias = provinciaService.getAll();  // Usamos el servicio para obtener la lista de provincias

        model.addAttribute("headers", headers);
        model.addAttribute("rows", provincias);

        return "layout";  // Retorna la vista con los datos
    }
}
