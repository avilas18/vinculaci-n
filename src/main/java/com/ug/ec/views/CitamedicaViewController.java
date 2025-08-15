package com.ug.ec.views;

import com.ug.ec.pojos.citamedica.*;
import com.ug.ec.service.CitaMedicaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/citas_medicas")
public class CitamedicaViewController {

    @Autowired
    private CitaMedicaService clientService;

    @GetMapping("/formCitaMedica")
    public String formCitaMedica(Model model) {
        model.addAttribute("tipo", "formcita");
        model.addAttribute("title", "Formulario de Cita Medica");
        model.addAttribute("headerTitle", "Gestionar Cita Medica");
        model.addAttribute("content", "/citaMedica/formCitaMedica :: content");

        // Agregar objeto vacío para el formulario
        model.addAttribute("citaMedica", new CitaMedicaSaveDTO());
        return "layout/layout";
    }

    @PostMapping("/guardar")
    public String createCitamedica(@ModelAttribute CitaMedicaSaveDTO citaMedicaSaveDTO,
                                   RedirectAttributes redirectAttributes) {
        try {
            clientService.create(citaMedicaSaveDTO);
            redirectAttributes.addFlashAttribute("mensaje", "Cita médica creada exitosamente");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", "Error al crear la cita médica: " + e.getMessage());
        }
        return "redirect:/agendamiento_citas/formAgendamientoCita";
    }

    @GetMapping("/listcitamedica")
    public String getAllCitamedica(Model model) {
        // Configuración de la vista
        model.addAttribute("tipo", "citamedicalist");
        model.addAttribute("title", "Cita Médica");
        model.addAttribute("headerTitle", "Consultar Citas Médicas");
        model.addAttribute("content", "fragments/datatable :: datatableCitamedica(title = 'Citas Médicas', headers = ${headers}, items = ${rows})");

        // Cabeceras de la tabla
        List<String> headers = List.of("ID", "Fecha de Cita", "Motivo de Consulta", "Estado");

        List<CitaMedicaDTO> citasMedicas = clientService.getAll();

        model.addAttribute("headers", headers);
        model.addAttribute("rows", citasMedicas);

        return "layout/layout";
    }

    // Editar Cita Médica
    @GetMapping("/editar/{id}")
    public String editCitaMedica(@PathVariable("id") Long id, Model model, RedirectAttributes redirectAttributes) {
        try {
            CitaMedicaDTO citaMedica = clientService.getById(id);
            if (citaMedica == null) {
                redirectAttributes.addFlashAttribute("mensaje", "Error: No se encontró la cita médica con ID: " + id);
                return "redirect:/citas_medicas/listcitamedica";
            }

            model.addAttribute("tipo", "formcita");
            model.addAttribute("title", "Editar Cita Médica");
            model.addAttribute("headerTitle", "Editar Cita Médica");
            model.addAttribute("content", "/citaMedica/formCitaMedica :: content");
            model.addAttribute("citaMedica", citaMedica);

            return "layout/layout";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", "Error al cargar la cita médica: " + e.getMessage());
            return "redirect:/citas_medicas/listcitamedica";
        }
    }

    // Actualizar Cita Médica
    @PutMapping("/actualizar")
    public String updateCitaMedica(@ModelAttribute CitaMedicaSaveDTO citaMedicaSaveDTO,
                                   RedirectAttributes redirectAttributes) {
        try {
            clientService.update(citaMedicaSaveDTO);
            redirectAttributes.addFlashAttribute("mensaje", "Cita médica actualizada exitosamente");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", "Error al actualizar la cita médica: " + e.getMessage());
        }
        return "redirect:/citas_medicas/listcitamedica";
    }

    // Eliminar Cita Médica
    @DeleteMapping("/eliminar/{id}")
    public String deleteCitaMedica(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
        try {
            clientService.delete(id);
            redirectAttributes.addFlashAttribute("mensaje", "Cita médica eliminada exitosamente");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", "Error al eliminar la cita médica: " + e.getMessage());
        }
        return "redirect:/citas_medicas/listcitamedica";
    }
}