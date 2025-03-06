package com.ug.ec.views;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.ug.ec.pojos.persona.*;
import com.ug.ec.service.PersonaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/personas")
public class PersonaViewController {

    @Autowired
    private PersonaService clientService;  // Inyectas el servicio que ahora maneja las provincias

    @GetMapping("/form")
    public String personaForm(Model model) {
        model.addAttribute("tipo", "personas");
        model.addAttribute("title", "Formulario Persona");
//        model.addAttribute("headerTitle", "Gestionar Persona");
        model.addAttribute("content", "personas/form :: content");
        return "layout";
    }

    @PostMapping("/guardar")
    public String createPersona(@ModelAttribute PersonaSaveDTO personaSaveDTO) {
        clientService.create(personaSaveDTO);
        return "redirect:/personas/listpersona";
    }



    @GetMapping("/listpersona")
    public String getAllPersonas(Model model) {

        // Configuración de la vista
        model.addAttribute("tipo", "personaslist");
        model.addAttribute("title", "Personas");
        model.addAttribute("headerTitle", "Consultar Personas");

        // Cabeceras de la tabla
        List<String> headers = List.of("ID", "Primer Apellido", "Segundo Apellido", "Primer Nombre", "Segundo Nombre",
                "Cédula", "Teléfono", "Dirección", "Correo Electrónico", "Estado");


        List<PersonaDTO> personas = clientService.getAll();

        model.addAttribute("headers", headers);
        model.addAttribute("rows", personas);

        return "layout";
    }

    // En tu metodo buscarPersona
    @PostMapping("/buscar")
    public String buscarPersona(@ModelAttribute("cedula") String cedula, Model model, RedirectAttributes redirectAttributes) {
        // Llamamos al servicio para obtener los datos de la persona por ID
        PersonaDTO persona = clientService.getByCedula(cedula);

        // Si la persona no se encuentra
        if (persona == null) {
            model.addAttribute("mensaje", "No se encontró la persona con la cédula: " + cedula);
            return "redirect:/personas/form"; // Redirigir al formulario
        }

        // Si la persona se encuentra, agregamos los datos al modelo
        redirectAttributes.addFlashAttribute("persona", persona); // Usamos addFlashAttribute para que sobrevivan al redireccionamiento

        return "redirect:/personas/form"; // Redirige de nuevo al formulario
    }

    @GetMapping("/editar/{id}")
    public String editarPersona(@PathVariable("id") Long id, Model model) {
        PersonaDTO persona = clientService.getById(id);
        if (persona == null) {
            model.addAttribute("mensaje", "No se encontró la persona con ID: " + id);
            return "redirect:/personas/listpersona";
        }
        model.addAttribute("persona", persona);
        return "layout"; // Aquí carga el modal con los datos
    }

    @PostMapping("/actualizar")
    public String actualizarPersona(@ModelAttribute PersonaSaveDTO personaSaveDTO, RedirectAttributes redirectAttributes) {
        try {
            clientService.update(personaSaveDTO);
            redirectAttributes.addFlashAttribute("mensaje", "Persona actualizada exitosamente");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", "Error al actualizar la persona: " + e.getMessage());
        }
        return "redirect:/personas/listpersona";
    }


    @PostMapping("/eliminar/{id}")
    public String deletePersona(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
        try {
            PersonaDTO persona = clientService.getById(id);
            if (persona == null) {
                redirectAttributes.addFlashAttribute("mensaje", "No se encontró la persona con ID: " + id);
                return "redirect:/personas/listpersona";
            }
            clientService.delete(id);
            redirectAttributes.addFlashAttribute("mensaje", "Persona eliminada exitosamente");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", "Error al eliminar la persona: " + e.getMessage());
        }
        return "redirect:/personas/listpersona";
    }






}
