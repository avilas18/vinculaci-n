package com.ug.ec.views;

import com.ug.ec.pojos.canton.*;
import com.ug.ec.pojos.provincia.*; // DTO de Provincia
import com.ug.ec.service.CantonService;
import com.ug.ec.service.ProvinciaService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import java.util.List;

@Controller
@RequestMapping("/cantones")
public class CantonViewController {

    @Autowired
    private CantonService cantonService;

    @Autowired
    private ProvinciaService provinciaService;

    @GetMapping("/formCanton")
    public String cantonForm(Model model) {
        model.addAttribute("tipo", "formcanton");
        model.addAttribute("title", "Formulario Cantón");
        model.addAttribute("headerTitle", "Gestionar Cantón");
        model.addAttribute("content", "canton/formCanton :: content");

        // 🔹 Obtener la lista de provincias desde el servicio y enviarla al modelo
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
        }

        return "redirect:/cantones/listcanton";
    }

    @GetMapping("/listcanton")
    public String getAllCantones(Model model) {
        // Cabeceras de la tabla cantón
        model.addAttribute("tipo", "cantonlist");
        model.addAttribute("title", "Cantón");
        model.addAttribute("headerTitle", "Consultar Cantón");
        List<String> headers = List.of("ID", "Nombre del Cantón", "Estado", "Provincia");

        List<CantonDTO> cantones = cantonService.getAll();

        model.addAttribute("headers", headers);
        model.addAttribute("rows", cantones);

        return "layout/layout";
    }

    @GetMapping("/editar/{id}")
    public String editarCanton(@PathVariable("id") Long id, Model model) {
        CantonDTO canton = cantonService.getById(id);
        if (canton == null) {
            model.addAttribute("mensaje", "No se encontró el cantón con ID: " + id);
            return "redirect:/cantones/listcanton";
        }
        model.addAttribute("canton", canton);
        return "layout/layout";
    }

    @PutMapping("/actualizar")
    public String actualizarCanton(@ModelAttribute CantonSaveDTO cantonSaveDTO, RedirectAttributes redirectAttributes) {
        try {
            cantonService.update(cantonSaveDTO);
            redirectAttributes.addFlashAttribute("mensaje", "Cantón actualizado exitosamente");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", "Error al actualizar el cantón: " + e.getMessage());
        }
        return "redirect:/cantones/listcanton";
    }

    @DeleteMapping("/eliminar/{id}")
    public String deleteCanton(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
        try {
            cantonService.delete(id);
            redirectAttributes.addFlashAttribute("mensaje", "Cantón eliminado exitosamente");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", "Error al eliminar el cantón: " + e.getMessage());
        }
        return "redirect:/cantones/listcanton";
    }
}
