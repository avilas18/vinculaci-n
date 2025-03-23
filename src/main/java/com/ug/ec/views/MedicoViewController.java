package com.ug.ec.views;

import com.ug.ec.pojos.medico.*;
import com.ug.ec.pojos.persona.PersonaDTO;
import com.ug.ec.pojos.persona.PersonaSaveDTO;
import com.ug.ec.pojos.usuario.UsuarioDTO;
import com.ug.ec.pojos.usuario.UsuarioSaveDTO;
import com.ug.ec.service.MedicoService;
import com.ug.ec.service.PersonaService;
import com.ug.ec.service.UsuarioService;
import io.jsonwebtoken.io.IOException;
import org.apache.tomcat.util.codec.binary.Base64;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.sql.rowset.serial.SerialBlob;
import java.sql.Blob;
import java.sql.SQLException;
import java.util.List;
import java.util.Arrays;

@Controller
@RequestMapping("/medicos")
public class MedicoViewController {

    @Autowired
    private MedicoService clientService;

    @Autowired
    private PersonaService personaService;

    @Autowired
    private UsuarioService usuarioService;

    @GetMapping("/formMedico")
    public String formMedico(Model model) {
        model.addAttribute("tipo", "formmedico");
        model.addAttribute("title", "Formulario de Medicos");
        model.addAttribute("headerTitle", "Gestionar Medicos");
        model.addAttribute("content", "medico/formMedico :: content");

        model.addAttribute("personas", personaService.getAll());
        model.addAttribute("usuarios", usuarioService.getAll());

        model.addAttribute("medico", new MedicoSaveDTO());
        model.addAttribute("persona", new PersonaSaveDTO());
        model.addAttribute("usuario", new UsuarioSaveDTO());

        return "layout/layout";
    }


    @PostMapping("/guardar")
    public String createMedico(
            @RequestParam("especialidad") String especialidad,
            @RequestParam("persona") Long persona,
            @RequestParam("usuario") Long usuario,
            @RequestParam(value = "firmaBase64", required = false) String firmaBase64,
            @RequestParam(value = "selloBase64", required = false) String selloBase64,
            RedirectAttributes redirectAttributes) {
        try {
            MedicoSaveDTO medicoSaveDTO = new MedicoSaveDTO();
            medicoSaveDTO.setEspecialidad(especialidad);
            medicoSaveDTO.setPersona(persona);
            medicoSaveDTO.setUsuario(usuario);

            // Convertir Base64 a Blob
            if (firmaBase64 != null && !firmaBase64.isEmpty()) {
                byte[] firmaBytes = Base64.decodeBase64(firmaBase64);
                medicoSaveDTO.setFirma(new SerialBlob(firmaBytes));
            }

            if (selloBase64 != null && !selloBase64.isEmpty()) {
                byte[] selloBytes = Base64.decodeBase64(selloBase64);
                medicoSaveDTO.setSello(new SerialBlob(selloBytes));
            }

            clientService.create(medicoSaveDTO);
            redirectAttributes.addFlashAttribute("mensaje", "Médico guardado exitosamente.");
            return "redirect:/medicos/list"; // Redirige si todo está bien
        } catch (Exception e) {
            String errorMessage = e.getMessage();

            // Verificar si el error es por clave duplicada
            if (errorMessage.contains("Duplicate entry") && errorMessage.contains("medicos")) {
                redirectAttributes.addFlashAttribute("mensaje",
                        "Error: No es posible ingresar este médico porque ya existe un médico con la misma persona o usuario.");
            } else {
                redirectAttributes.addFlashAttribute("mensaje", "Error al guardar el médico: " + errorMessage);
            }

            return "redirect:/medicos/formMedico"; // Redirige con el error
        }
    }



    @GetMapping("/list")
    public String getAllMedicos(Model model) {
        // Cabeceras de la tabla de Medicos
        model.addAttribute("tipo", "medicoslist");
        model.addAttribute("title", "Medicos");
        model.addAttribute("headerTitle", "Consultar Medicos");
        List<String> headers = List.of("Cedula","Médico", "Usuario",  "Especialidad");

        List<MedicoDTO> medicos = clientService.getAll();

        model.addAttribute("headers", headers);
        model.addAttribute("rows", medicos);

        model.addAttribute("personas", personaService.getAll());
        model.addAttribute("usuarios", usuarioService.getAll());

        return "layout/layout";
    }


    @GetMapping("/calendarioMedico")
    public String calendarioMedicos(Model model) {
        model.addAttribute("tipo", "calendariomedico");
        model.addAttribute("title", "Calendario de Médicos");
        model.addAttribute("headerTitle", "Horarios Disponibles");
        model.addAttribute("content", "medico/calendarioMedico :: content");
        return "layout/layout";
    }

    @GetMapping("/editar/{id}")
    public String editarMedico(@PathVariable("id") Long id, Model model) {
        MedicoDTO medico = clientService.getById(id);
        if (medico == null) {
            model.addAttribute("mensaje", "No se encontró el médico con ID: " + id);
            return "redirect:/medicos/list";
        }
        model.addAttribute("medico", medico);
        return "layout/layout";
    }

    @PutMapping("/actualizar")
    public String actualizarMedico(@ModelAttribute MedicoSaveDTO medicoSaveDTO, RedirectAttributes redirectAttributes) {
        try {
            clientService.update(medicoSaveDTO);
            redirectAttributes.addFlashAttribute("mensaje", "Médico actualizado exitosamente");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", "Error al actualizar el médico: " + e.getMessage());
        }
        return "redirect:/medicos/list";
    }

    @DeleteMapping("/eliminar/{id}")
    public String deleteMedico(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
        try {
            clientService.delete(id);
            redirectAttributes.addFlashAttribute("mensaje", "Médico eliminado exitosamente");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", "Error al eliminar el médico: " + e.getMessage());
        }
        return "redirect:/medicos/list";
    }



}