package com.ug.ec.views;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;


import com.ug.ec.pojos.establecimiento.*;
import com.ug.ec.service.EstablecimientoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import java.util.List;

@Controller
@RequestMapping("/establecimientos")
public class EstablecimientoViewController {
    @Autowired
    private EstablecimientoService clientService;

    @GetMapping("/formEstablecimiento")
    public String formEstablecimiento(Model model) {
        model.addAttribute("tipo", "formestablecimiento");
        model.addAttribute("title", "Formulario Establecimiento");
        model.addAttribute("headerTitle", "Gestionar Establecimiento");
        model.addAttribute("content", "establecimiento/formEstablecimiento :: content");
        return "layout/layout";
    }

    //@PostMapping("/guardar")
    //public String create(@ModelAttribute EstablecimientoSaveDTO establecimientoSaveDTO, RedirectAttributes redirectAttributes) {
    //    EstablecimientoDTO nuevoEstablecimiento = clientService.create(establecimientoSaveDTO);
//
   //      redirectAttributes.addFlashAttribute("nuevoEstablecimiento", nuevoEstablecimiento);
//
   //      return "redirect:/usuarios/formUsuarios";  // Redirige al formulario de usuario
    //}
    //@PostMapping("/guardar")
    //public String create(@ModelAttribute EstablecimientoSaveDTO establecimientoSaveDTO)   {
      //  clientService.create(establecimientoSaveDTO);
        //return "redirect:/establecimientos/listestablecimiento";
    //}


    @GetMapping("/listestablecimiento")
    public String getAll(Model model) {
        // Cabeceras de la tabla establecimiento
        model.addAttribute("tipo", "establecimientolist");
        model.addAttribute("title", "Establecimiento");
        model.addAttribute("headerTitle", "Consultar Establecimiento");

        List<String> headers = List.of("ID", "Institución", "Establecimiento", "Fecha de Creacion", "Código único", "estado");

        List<EstablecimientoDTO> establecimientos = clientService.getAll();

        model.addAttribute("headers", headers);
        model.addAttribute("rows", establecimientos);

        return "layout/layout";

    }
    @GetMapping("/editar/{id}")
    public String editarEstablecimiento(@PathVariable("id") Long id, Model model) {
        EstablecimientoDTO establecimiento = clientService.getById(id);
        if (establecimiento == null) {
            model.addAttribute("mensaje", "No se encontró el establecimiento con ID: " + id);
            return "redirect:/establecimientos/listestablecimiento";
        }
        model.addAttribute("establecimiento", establecimiento);
        return "layout/layout";
    }

    @PutMapping("/actualizar")
    public String actualizarEstablecimiento(@ModelAttribute EstablecimientoSaveDTO establecimientoSaveDTO, RedirectAttributes redirectAttributes) {
        try {
            clientService.update(establecimientoSaveDTO);
            redirectAttributes.addFlashAttribute("mensaje", "Establecimiento actualizado exitosamente");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", "Error al actualizar el establecimiento: " + e.getMessage());
        }
        return "redirect:/establecimientos/listestablecimiento";
    }


    @DeleteMapping("/eliminar/{id}")
    public String deleteEstablecimiento(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
        try {
            clientService.delete(id);
            redirectAttributes.addFlashAttribute("mensaje", "Establecimiento eliminado exitosamente");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", "Error al eliminar el establecimiento: " + e.getMessage());
        }
        return "redirect:/establecimientos/listestablecimiento";
    }


    @PostMapping("/modal/guardar")
    public String create(@ModelAttribute EstablecimientoSaveDTO dto, RedirectAttributes redirectAttributes) {
        EstablecimientoDTO establecimiento =  clientService.create(dto);

        redirectAttributes.addFlashAttribute("selectedEstablecimiento", establecimiento);

        return "redirect:/usuarios/formUsuarios";
    }






}