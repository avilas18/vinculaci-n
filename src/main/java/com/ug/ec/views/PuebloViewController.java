package com.ug.ec.views;

import com.ug.ec.service.PuebloService;
import com.ug.ec.pojos.pueblo.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/pueblos")
public class PuebloViewController {

    @Autowired
    private PuebloService clientService;

    @GetMapping("/formPueblo")
    public String formPueblo(Model model) {
        model.addAttribute("tipo", "formpueblo");
        model.addAttribute("title", "Formulario Pueblo");
        model.addAttribute("headerTitle", "Gestionar Pueblo");
        model.addAttribute("content", "pueblo/formPueblo :: content");
        return "layout/layout";
    }
    @PostMapping("/guardar")
    public String createPueblo(@ModelAttribute PuebloSaveDTO puebloSaveDTO) {
        clientService.create(puebloSaveDTO);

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

        List<PuebloDTO> pueblos = clientService.getAll();

        model.addAttribute("headers", headers);
        model.addAttribute("rows", pueblos);

        return "layout/layout";
    }

    @GetMapping("/editar/{id}")
    public String editarPueblo(@PathVariable("id") Long id, Model model) {
        PuebloDTO pueblo = clientService.getById(id);
        if (pueblo == null) {
            model.addAttribute("mensaje", "No se encontró el pueblo con ID: " + id);
            return "redirect:/pueblos/listpueblo";
        }
        model.addAttribute("pueblo", pueblo);
        return "layout/layout";
    }

    @PostMapping("/actualizar")
    public String actualizarPueblo(@ModelAttribute PuebloSaveDTO puebloSaveDTO, RedirectAttributes redirectAttributes) {
        try {
            clientService.update(puebloSaveDTO);
            redirectAttributes.addFlashAttribute("mensaje", "Pueblo actualizado exitosamente");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", "Error al actualizar el pueblo: " + e.getMessage());
        }
        return "redirect:/pueblos/listpueblo";
    }

    @PostMapping("/eliminar/{id}")
    public String eliminarPueblo(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
        try {
            PuebloDTO pueblo = clientService.getById(id);
            if (pueblo == null) {
                redirectAttributes.addFlashAttribute("mensaje", "No se encontró el pueblo con ID: " + id);
                return "redirect:/pueblos/listpueblo";
            }
            clientService.delete(id);
            redirectAttributes.addFlashAttribute("mensaje", "Pueblo eliminado exitosamente");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", "Error al eliminar el pueblo: " + e.getMessage());
        }
        return "redirect:/pueblos/listpueblo";
    }
}

