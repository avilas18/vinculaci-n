package com.ug.ec.views;

import com.ug.ec.pojos.canton.*;
import com.ug.ec.pojos.provincia.*; // DTO de Provincia
import com.ug.ec.service.CantonService;
import com.ug.ec.service.ProvinciaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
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
        return "layout/layout";
    }

    @PostMapping("/guardar")
    public String createLocalidad(@ModelAttribute("provincia") ProvinciaSaveDTO provinciaSaveDTO,
                                  @ModelAttribute("canton") CantonSaveDTO cantonSaveDTO)   {

        // Crear la provincia usando el servicio
        ProvinciaDTO provinciaResponse = provinciaService.create(provinciaSaveDTO);

        if (provinciaResponse != null) {
            Long provinciaId = provinciaResponse.getId();
            cantonSaveDTO.setProvincia(provinciaId);

            // Crear el cantón usando el servicio
            CantonDTO cantonResponse = cantonService.create(cantonSaveDTO);
        }

        return "redirect:/cantones/listcanton";
    }

    @PostMapping("/actualizar")
    public String updateLocalidad(@ModelAttribute("provincia") ProvinciaSaveDTO provinciaSaveDTO,
                                  @ModelAttribute("canton") CantonSaveDTO cantonSaveDTO) {

        // Actualizar la provincia usando el servicio
        ProvinciaDTO provinciaResponse = provinciaService.update(provinciaSaveDTO);

        if (provinciaResponse != null) {
            Long provinciaId = provinciaResponse.getId();
            cantonSaveDTO.setProvincia(provinciaId);

            // Actualizar el cantón usando el servicio
            CantonDTO cantonResponse = cantonService.update(cantonSaveDTO);
        }

        return "redirect:/cantones/listcanton";
    }

}