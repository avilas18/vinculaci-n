package com.ug.ec.controller.views;

import com.ug.ec.dto.canton.CantonCreateDto;

import com.ug.ec.dto.canton.CantonDto;
import com.ug.ec.dto.provincia.ProvinciaDto; // DTO de Provincia
import com.ug.ec.exception.CustomException;
import com.ug.ec.service.CantonService;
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


@Controller
@RequestMapping("/localidades")
public class  LocalidadViewController {

    @Autowired
    private ProvinciaService provinciaService;

    @Autowired
    private CantonService cantonService;

    @GetMapping("/formLocalidad")
    public String formLocalidad(Model model) {
        model.addAttribute("tipo", "formlocalidad");
        model.addAttribute("title", "Formulario Localidad");
        model.addAttribute("headerTitle", "Gestionar Localidad");
        model.addAttribute("content", "Localidad/formLocalidad :: content");
        return "layout";
    }

    @PostMapping("/guardar")
    public String createLocalidad(@ModelAttribute("provincia") ProvinciaDto provinciaDto,
                                  @ModelAttribute("canton") CantonCreateDto cantonCreateDto) throws CustomException {

        // Crear la provincia usando el servicio
        ProvinciaDto provinciaResponse = provinciaService.create(provinciaDto);

        if (provinciaResponse != null) {
            Long provinciaId = provinciaResponse.getId();
            cantonCreateDto.setProvincia(provinciaId);

            // Crear el cantón usando el servicio
            CantonDto cantonResponse = cantonService.create(cantonCreateDto);
        }

        return "redirect:/localidades/formLocalidad";
    }
}

