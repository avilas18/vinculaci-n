package com.ug.ec.views;


import com.ug.ec.pojos.establecimiento.EstablecimientoSaveDTO;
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
        try {
            clientService.create(dto);
            redirectAttributes.addFlashAttribute("message", "El usuario ha sido creado correctamente.");
            sessionStatus.setComplete();
            return "redirect:/usuarios/listusuarios"; // Redirige si todo está bien
        } catch (Exception e) {
            String errorMessage = e.getMessage();

            // Verificar si el error es por clave duplicada
            if (errorMessage.contains("Duplicate entry") && errorMessage.contains("usuarios")) {
                redirectAttributes.addFlashAttribute("message", "Error: No es posible ingresar este usuario porque ya existe un usuario con el mismo username o email.");
            } else {
                redirectAttributes.addFlashAttribute("message", "Error al guardar el usuario: " + errorMessage);
            }

            return "redirect:/usuarios/formUsuarios"; // Redirige con el error
        }
    }


    @GetMapping("/formUpdateUsuario")
    public String showUpdateForm(@RequestParam(value = "id", required = false) Long id, Model model) {
        if (id == null) {
            model.addAttribute("mensaje", "ID de usuario no proporcionado.");
            return "redirect:/usuarios/listusuarios";
        }

        UsuarioDTO usuario;
        try {
            usuario = clientService.getById(id);
            if (usuario == null) {
                model.addAttribute("mensaje", "No se encontró el usuario con ID: " + id);
                return "redirect:/usuarios/listusuarios";
            }
        } catch (Exception e) {
            model.addAttribute("mensaje", "Error al obtener el usuario con ID: " + id + ". " + e.getMessage());
            return "redirect:/usuarios/listusuarios";
        }

        model.addAttribute("tipo", "formUpdateUsuario");
        model.addAttribute("title", "Actualizar Usuario");
        model.addAttribute("content", "usuarios/formUpdateUsuario :: formUpdateUsuario");

        model.addAttribute("usuario", usuario);
        model.addAttribute("establecimientos", establecimientoService.getAll());
        model.addAttribute("roles", rolService.getAll());

        return "layout/layout";
    }

    @PostMapping("/modal/guardar")
    public String create(@ModelAttribute UsuarioSaveDTO dto, RedirectAttributes redirectAttributes) {
        UsuarioDTO usuario = clientService.create(dto);

        redirectAttributes.addFlashAttribute("selectedUser", usuario);

        return "redirect:/pacientes/formPacientes";
    }
    @PostMapping("/medico/guardar")
    public String create(@ModelAttribute UsuarioSaveDTO usuarioSaveDTO)   {
        clientService.create(usuarioSaveDTO);
        return "redirect:/medicos/formMedico";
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
            if (id == null || id <= 0) {
                redirectAttributes.addFlashAttribute("mensaje", "ID de usuario inválido");
                return "redirect:/usuarios/listusuarios";
            }

            clientService.delete(id);  // Llamada al servicio
            redirectAttributes.addFlashAttribute("mensaje", "Usuario eliminado exitosamente");
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("mensaje", e.getMessage());
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", "Error inesperado al eliminar el usuario.");
        }
        return "redirect:/usuarios/listusuarios";  // Redirige a la lista de usuarios
    }



}
