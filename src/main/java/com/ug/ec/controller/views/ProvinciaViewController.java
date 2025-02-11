package com.ug.ec.controller.views;

import com.ug.ec.controller.apis.ProvinciaController;
import com.ug.ec.dto.provincia.ProvinciaDto;
import com.ug.ec.exception.CustomException;
import com.ug.ec.service.ProvinciaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;
import java.util.ArrayList;

@Controller
@RequestMapping("/provincias")
public class ProvinciaViewController {

    @Autowired
    private ProvinciaController provinciaController; // Usamos el controlador API en vez del servicio

    @GetMapping("/formProvincia")
    public String formProvincia(Model model) {
        model.addAttribute("tipo", "formprovincia");
        model.addAttribute("title", "Formulario Provincia");
        model.addAttribute("headerTitle", "Gestionar Localidad");
        model.addAttribute("content", "provincia/formProvincia :: content");
        return "layout";
    }

    @PostMapping("/guardar")
    public String createProvincia(@ModelAttribute ProvinciaDto provinciaDto) throws CustomException {
        provinciaController.createProvincia(provinciaDto, new BeanPropertyBindingResult(provinciaDto, "provinciaDto"));
        return "redirect:/provincias/listprovincia";
    }


    @GetMapping("/listprovincia")
    public String getAllProvincias(Model model) {
        // Configuración de la vista
        model.addAttribute("tipo", "provinciaslist");
        model.addAttribute("title", "Provincias");
        model.addAttribute("headerTitle", "Consultar Provincias");

        // Cabeceras de la tabla
        List<String> headers = List.of("ID", "Nombre de la Provincia");

        // Obtener datos del API de provincias
        ResponseEntity<List<ProvinciaDto>> responseEntity = provinciaController.getAllProvincias();
        List<ProvinciaDto> provincias = responseEntity.getBody();

        model.addAttribute("headers", headers);
        model.addAttribute("rows", provincias);

        return "layout";
    }
}
