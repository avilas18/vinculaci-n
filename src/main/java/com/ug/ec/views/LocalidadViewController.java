package com.ug.ec.views;

import com.ug.ec.pojos.canton.*;
import com.ug.ec.pojos.provincia.*; // DTO de Provincia
import com.ug.ec.service.CantonService;
import com.ug.ec.service.ProvinciaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;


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
        // 🔹 Obtener la lista de provincias y enviarla a la vista
        List<ProvinciaDTO> provincias = provinciaService.getAll();
        model.addAttribute("provincias", provincias);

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

    @PutMapping("/actualizar")
    public String updateLocalidad(@ModelAttribute("provincia") ProvinciaSaveDTO provinciaSaveDTO,
                                  @ModelAttribute("canton") CantonSaveDTO cantonSaveDTO, RedirectAttributes redirectAttributes) {
        try {
            provinciaService.update(provinciaSaveDTO);
            cantonService.update(cantonSaveDTO);

            redirectAttributes.addFlashAttribute("mensaje", "Localidad actualizada exitosamente");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", "Error al actualizar la localidad: " + e.getMessage());
        }

        return "redirect:/cantones/listcanton";
    }

}