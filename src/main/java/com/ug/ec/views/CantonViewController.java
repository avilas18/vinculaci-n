package com.ug.ec.views;
import com.ug.ec.pojos.canton.*;
import com.ug.ec.service.CantonService;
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
    private CantonService clientService;

    @GetMapping("/formCanton")
    public String cantonForm(Model model) {
        model.addAttribute("tipo", "formcanton");
        model.addAttribute("title", "Formulario Canton");
        model.addAttribute("headerTitle", "Gestionar Cantones");
        model.addAttribute("content", "canton/formCanton :: content");
        return "layout/layout";
    }




    @GetMapping("/listcanton")
    public String getAllCantones(Model model) {
        // Cabeceras de la tabla cantón
        model.addAttribute("tipo", "cantonlist");
        model.addAttribute("title", "Cantón");
        model.addAttribute("headerTitle", "Consultar Cantón");
        List<String> headers = List.of("ID", "Nombre del Cantón", "Estado", "Provincia");

        List<CantonDTO> cantones = clientService.getAll();

        model.addAttribute("headers", headers);
        model.addAttribute("rows", cantones);

        return "layout/layout";
    }

    @GetMapping("/editar/{id}")
    public String editarCanton(@PathVariable("id") Long id, Model model) {
        CantonDTO canton = clientService.getById(id);
        if (canton == null) {
            model.addAttribute("mensaje", "No se encontró el cantón con ID: " + id);
            return "redirect:/cantones/listcanton";
        }
        model.addAttribute("canton", canton);
        return "layout/layout";
    }

    @PostMapping("/actualizar")
    public String actualizarCanton(@ModelAttribute CantonSaveDTO cantonSaveDTO, RedirectAttributes redirectAttributes) {
        try {
            clientService.update(cantonSaveDTO);
            redirectAttributes.addFlashAttribute("mensaje", "Cantón actualizado exitosamente");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", "Error al actualizar el cantón: " + e.getMessage());
        }
        return "redirect:/cantones/listcanton";
    }



    @PostMapping("/eliminar/{id}")
    public String deleteCanton(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
        try {
            CantonDTO canton = clientService.getById(id);
            if (canton == null) {
                redirectAttributes.addFlashAttribute("mensaje", "No se encontró el cantón con ID: " + id);
                return "redirect:/cantones/listcanton";
            }
            clientService.delete(id);
            redirectAttributes.addFlashAttribute("mensaje", "Cantón eliminado exitosamente");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", "Error al eliminar el cantón: " + e.getMessage());
        }
        return "redirect:/cantones/listcanton";
    }
}