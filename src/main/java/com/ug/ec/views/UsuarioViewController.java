package com.ug.ec.views;

import com.ug.ec.pojos.canton.CantonDTO;
import com.ug.ec.pojos.canton.CantonSaveDTO;
import com.ug.ec.pojos.establecimiento.EstablecimientoSaveDTO;
import com.ug.ec.pojos.paciente.PacienteSaveDTO;
import com.ug.ec.pojos.persona.PersonaDTO;
import com.ug.ec.pojos.usuario.UsuarioDTO;
import com.ug.ec.pojos.usuario.UsuarioSaveDTO;
import com.ug.ec.service.EstablecimientoService;
import com.ug.ec.service.RolService;
import com.ug.ec.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Arrays;
import java.util.List;

@Controller
@RequestMapping("/usuarios")
@SessionAttributes({"selectedEstablecimiento"})
public class UsuarioViewController {


    @Autowired
    private UsuarioService clientService;

    @Autowired
    private EstablecimientoService establecimientoService;

    @Autowired
    private RolService rolService;


    @GetMapping("/formUsuarios")
    public String NacionalidadesForm(Model model) {
        model.addAttribute("tipo", "formusuarios");
        model.addAttribute("title", "Formulario Usuario");
        //model.addAttribute("headerTitle", "Gestionar Localidad");
        model.addAttribute("content", "usuarios/formUsuarios :: content");

        model.addAttribute("establecimientos", establecimientoService.getAll());
        model.addAttribute("roles", rolService.getAll());

        model.addAttribute("usuario", new UsuarioSaveDTO());
        model.addAttribute("establecimiento", new EstablecimientoSaveDTO());

        return "layout/layout";
    }

    @GetMapping("/listusuarios")
    public String getAllUsuarios(Model model) {

        // Configuración de la vista
        model.addAttribute("tipo", "usuariolist");
        model.addAttribute("title", "Usuario");
        model.addAttribute("headerTitle", "Consultar Usuarios");

        // Cabeceras de la tabla
        List<String> headers = List.of("Usuario", "Establecimiento", "Rol");


        List<UsuarioDTO> personas = clientService.getAll();

        model.addAttribute("headers", headers);
        model.addAttribute("rows", personas);

        model.addAttribute("establecimientos", establecimientoService.getAll());
        model.addAttribute("roles", rolService.getAll());


        return "layout/layout";
    }

    @PostMapping("/guardar")
    public String create(@ModelAttribute UsuarioSaveDTO dto, SessionStatus sessionStatus, RedirectAttributes redirectAttributes) {

        clientService.create(dto);

        redirectAttributes.addFlashAttribute("message", "El usuario ha sido creado correctamente.");

        sessionStatus.setComplete();

        return "redirect:/usuarios/listusuarios";
    }

    @GetMapping("/editar/{id}")
    public String editarUsuario(@PathVariable("id") Long id, Model model) {
        UsuarioDTO usuario = clientService.getById(id);
        if (usuario == null) {
            model.addAttribute("mensaje", "No se encontró el usuario con ID: " + id);
            return "redirect:/usuarios/listusuarios";
        }
        model.addAttribute("usuario", usuario);
        return "layout/layout";
    }

    @PutMapping("/actualizar")
    public String actualizarUsuario(@ModelAttribute UsuarioSaveDTO usuarioSaveDTO, RedirectAttributes redirectAttributes) {
        try {
            clientService.update(usuarioSaveDTO);
            redirectAttributes.addFlashAttribute("mensaje", "Usuario actualizado exitosamente");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", "Error al actualizar el Usuario: " + e.getMessage());
        }
        return "redirect:/usuarios/listusuarios";
    }

    @DeleteMapping("/eliminar/{id}")
    public String deleteUsuario(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
        try {
            clientService.delete(id);
            redirectAttributes.addFlashAttribute("mensaje", "Usuario eliminado exitosamente");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", "Error al eliminar el Usuario: " + e.getMessage());
        }
        return "redirect:/usuarios/listusuarios";
    }

    @PostMapping("/modal/guardar")
    public String create(@ModelAttribute UsuarioSaveDTO dto, RedirectAttributes redirectAttributes) {
        UsuarioDTO usuario = clientService.create(dto);

        redirectAttributes.addFlashAttribute("selectedUser", usuario);

        return "redirect:/pacientes/formPacientes";
    }

}
