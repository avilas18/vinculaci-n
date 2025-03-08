package com.ug.ec.views;

import com.ug.ec.pojos.provincia.*;
import com.ug.ec.service.ProvinciaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/provincias")
public class ProvinciaViewController {

    @Autowired
    private ProvinciaService clientService;  // Inyectas el servicio que ahora maneja las provincias

    @GetMapping("/formProvincia")
    public String formProvincia(Model model) {
        model.addAttribute("tipo", "formprovincia");
        model.addAttribute("title", "Formulario Provincia");
        model.addAttribute("headerTitle", "Gestionar Localidad");
        model.addAttribute("content", "provincia/formProvincia :: content");
        return "layout";
    }

    @PostMapping("/guardar")
    public String createProvincia(@ModelAttribute ProvinciaSaveDTO provinciaSaveDTO){
        // Usamos el servicio para crear la provincia
        clientService.create(provinciaSaveDTO);
        return "redirect:/provincias/listprovincia";
    }

    @GetMapping("/listprovincia")
    public String getAllProvincias(Model model) {
        model.addAttribute("tipo", "provinciaslist");
        model.addAttribute("title", "Provincias");
        model.addAttribute("headerTitle", "Consultar Provincias");

        // Cabeceras de la tabla
        List<String> headers = List.of("ID", "Nombre de la Provincia", "Estado");

        // Llamada al servicio para obtener la lista de provincias
        List<ProvinciaDTO> provincias = clientService.getAll();  // Usamos el servicio para obtener la lista de provincias

        model.addAttribute("headers", headers);
        model.addAttribute("rows", provincias);

        return "layout";  // Retorna la vista con los datos
    }

    @GetMapping("/editar/{id}")
    public String editarProvincia(@PathVariable("id") Long id, Model model) {
        ProvinciaDTO provincia = clientService.getById(id);
        if (provincia == null) {
            model.addAttribute("mensaje", "No se encontró la provincia con ID: " + id);
            return "redirect:/provincias/listprovincia";
        }
        model.addAttribute("provincia", provincia);
        return "layout";
    }

    @PostMapping("/actualizar")
    public String actualizarProvincia(@ModelAttribute ProvinciaSaveDTO provinciaSaveDTO, RedirectAttributes redirectAttributes) {
        try {
            clientService.update(provinciaSaveDTO);
            redirectAttributes.addFlashAttribute("mensaje", "Provincia actualizada exitosamente");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", "Error al actualizar la provincia: " + e.getMessage());
        }
        return "redirect:/provincias/listprovincia";
    }

    @PostMapping("/eliminar/{id}")
    public String eliminarProvincia(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
        try {
            ProvinciaDTO provincia = clientService.getById(id);
            if (provincia == null) {
                redirectAttributes.addFlashAttribute("mensaje", "No se encontró la provincia con ID: " + id);
                return "redirect:/provincias/listprovincia";
            }
            clientService.delete(id);
            redirectAttributes.addFlashAttribute("mensaje", "Provincia eliminada exitosamente");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", "Error al eliminar la provincia: " + e.getMessage());
        }
        return "redirect:/provincias/listprovincia";
    }
}
