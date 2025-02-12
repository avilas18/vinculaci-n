package com.ug.ec.controller.views;
import com.ug.ec.controller.apis.CantonController;
import com.ug.ec.controller.apis.ParroquiaController;
import com.ug.ec.controller.apis.ProvinciaController; // Importar el controlador de Provincia
import com.ug.ec.controller.apis.PuebloController; // Importar el controlador de Pueblo
import com.ug.ec.dto.canton.CantonDto;
import com.ug.ec.dto.canton.CantonCreateDto;
import com.ug.ec.dto.parroquia.ParroquiaDto;
import com.ug.ec.dto.parroquia.ParroquiaCreateDto;

import com.ug.ec.dto.provincia.ProvinciaDto; // DTO de Provincia
import com.ug.ec.dto.pueblo.PuebloDto; // DTO de Pueblo
import com.ug.ec.exception.CustomException;
import com.ug.ec.service.CantonService;
import com.ug.ec.service.ParroquiaService;
import com.ug.ec.service.ProvinciaService;
import com.ug.ec.service.PuebloService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.client.RestTemplate;

@Controller
@RequestMapping("/personasregistros")
public class PersonaRegistroViewController {
    @Autowired
    private ProvinciaController provinciaController; // Usar controlador en vez de servicio

    @Autowired
    private CantonController cantonController; // Usar controlador en vez de servicio

    @GetMapping("/FormPersonaRegistro")
    public String FormPersonaRegistro(Model model) {
        model.addAttribute("tipo", "formpersonaregistro");
        model.addAttribute("title", "Formulario Registro de Personas");
        model.addAttribute("headerTitle", "Gestionar Registro de Personas");
        model.addAttribute("content", "personas/FormPersonaRegistro :: content");
        return "layout";
    }


}
