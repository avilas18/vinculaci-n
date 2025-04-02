package com.ug.ec.views;

import com.ug.ec.pojos.barrio.BarrioDTO;
import com.ug.ec.pojos.barrio.BarrioSaveDTO;
import com.ug.ec.pojos.canton.CantonDTO;
import com.ug.ec.pojos.contacto.ContactoSaveDTO;
import com.ug.ec.pojos.medico.MedicoDTO;
import com.ug.ec.pojos.nacionalidadetnica.NacionalidadEtnicaDTO;
import com.ug.ec.pojos.nacionalidadetnica.NacionalidadEtnicaSaveDTO;
import com.ug.ec.pojos.paciente.*;
import com.ug.ec.pojos.parroquia.ParroquiaDTO;
import com.ug.ec.pojos.persona.PersonaDTO;
import com.ug.ec.pojos.persona.PersonaSaveDTO;
import com.ug.ec.pojos.provincia.ProvinciaDTO;
import com.ug.ec.pojos.persona.*;
import com.ug.ec.pojos.usuario.UsuarioDTO;
import com.ug.ec.pojos.usuario.UsuarioSaveDTO;
import com.ug.ec.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/pacientes")
public class PacienteViewController {

    @Autowired
    private PacienteService clientService;

    @Autowired
    private PersonaService personaService;

    @Autowired
    private ProvinciaService provinciaService;

    @Autowired
    private CantonService cantonService;

    @Autowired
    private ParroquiaService parroquiaService;

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private NacionalidadEtnicaService nacionalidadEtnicaService;

    @Autowired
    private BarrioService barrioService;

    @Autowired
    private EstablecimientoService establecimientoService;

    @Autowired
    private RolService rolService;

    @Autowired
    private PuebloService puebloService;
    @Autowired
    private ContactoService contactoService;

    @Autowired
    private MedicoService medicoService;


    @GetMapping("/formPacientes")
    public String personaPacienteForm(Model model) {
        model.addAttribute("tipo", "formpaciente");
        model.addAttribute("title", "Formulario Paciente");
        model.addAttribute("headerTitle", "Gestionar Paciente");
        model.addAttribute("content", "pacientes/formPacientes :: content");

        model.addAttribute("personas", personaService.getAll());
        model.addAttribute("barrios", barrioService.getAll());
        model.addAttribute("etnias", nacionalidadEtnicaService.getAll());
        model.addAttribute("usuarios", usuarioService.getAll());
        model.addAttribute("establecimientos", establecimientoService.getAll());

        model.addAttribute("roles", rolService.getAll());
        model.addAttribute("parroquias", parroquiaService.getAll());
        model.addAttribute("pueblos", puebloService.getAll());
        model.addAttribute("contactos_paciente", contactoService.getAll());

        // Obtener todas las personas
        List<PersonaDTO> personas = personaService.getAll();

        // Obtener todos los médicos
        List<MedicoDTO> medicos = medicoService.getAll();

        // Obtener todos los pacientes
        List<UsuarioDTO> usuarios = usuarioService.getAll();


        // Filtrar las personas que no están asociadas ni a un médico ni a un paciente
        List<PersonaDTO> personasFiltradas = personas.stream()
                .filter(persona -> medicos.stream().noneMatch(medico -> medico.getPersona().getId().equals(persona.getId())))
                .filter(persona -> usuarios.stream().noneMatch(usuario -> usuario.getPaciente() != null && usuario.getPaciente().getPersona().getId().equals(persona.getId())))
                .collect(Collectors.toList());



        model.addAttribute("paciente", new PacienteSaveDTO());
        model.addAttribute("persona", new PersonaSaveDTO());
        model.addAttribute("barrio", new BarrioSaveDTO());
        model.addAttribute("etnia", new NacionalidadEtnicaSaveDTO());
        model.addAttribute("usuario", new UsuarioSaveDTO());
        model.addAttribute("contacto", new ContactoSaveDTO());
        return "layout/layout";
    }

    @PostMapping("/guardar")
    public String createPaciente(@ModelAttribute PacienteSaveDTO pacienteSaveDTO, RedirectAttributes redirectAttributes) {
        try {
            clientService.create(pacienteSaveDTO);
            redirectAttributes.addFlashAttribute("mensaje", "Paciente registrado correctamente.");
            return "redirect:/pacientes/list"; // Redirige a la lista si todo está bien
        } catch (Exception e) {
            String errorMessage = e.getMessage();

            // Verificar si el error es por clave duplicada
            if (errorMessage.contains("Duplicate entry") && errorMessage.contains("pacientes")) {
                redirectAttributes.addFlashAttribute("mensaje", "Error: No es posible ingresar este paciente porque ya existe un paciente con la misma persona o usuario.");
            } else {
                redirectAttributes.addFlashAttribute("mensaje", "Error al guardar el paciente: " + errorMessage);
            }

            return "redirect:/pacientes/formPacientes"; // Redirige con el error
        }
    }





    @GetMapping("/list")
    public String getAllPacientes(Model model) {
        // Configuración de la vista
        model.addAttribute("tipo", "pacienteslist");
        model.addAttribute("title", "Pacientes");
        model.addAttribute("headerTitle", "Consultar Pacientes");


        List<String> headers = List.of("Cedula", "Paciente", "Usuario", "Edad","Origen Étnico","Fecha Nacimiento",
                "Lugar Nacimiento", "Parentezco", "Observaciones");


        List<PacienteDTO> pacientes = clientService.getAll();


        model.addAttribute("headers", headers);
        model.addAttribute("rows", pacientes);


        model.addAttribute("personas", personaService.getAll());
        model.addAttribute("usuarios", usuarioService.getAll());
        model.addAttribute("nacionalidadesEtnicas", nacionalidadEtnicaService.getAll());
        model.addAttribute("barrios", barrioService.getAll());
        model.addAttribute("provincias", provinciaService.getAll());
        model.addAttribute("cantones", cantonService.getAll());
        model.addAttribute("parroquias", parroquiaService.getAll());
        model.addAttribute("contactos_paciente", contactoService.getAll());


        return "layout/layout";
    }

    // Editar paciente
    @GetMapping("/editar/{id}")
    public String editarPaciente(@PathVariable("id") Long id, Model model) {
        PacienteDTO paciente = clientService.getById(id);
        if (paciente == null) {
            model.addAttribute("mensaje", "No se encontró el paciente con ID: " + id);
            return "redirect:/pacientes/list";
        }
        model.addAttribute("paciente", paciente);
        return "layout/layout";
    }

    // Actualizar paciente
    @PutMapping("/actualizar")
    public String actualizarPaciente(@ModelAttribute PacienteSaveDTO pacienteSaveDTO, RedirectAttributes redirectAttributes) {
        try {
            clientService.update(pacienteSaveDTO);
            redirectAttributes.addFlashAttribute("mensaje", "Paciente actualizado exitosamente");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", "Error al actualizar el paciente: " + e.getMessage());
        }
        return "redirect:/pacientes/list";
    }
    @DeleteMapping("/eliminar/{id}")
    public String deletePaciente(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
        try {
            // Intentamos eliminar el paciente
            clientService.delete(id);

            // Si todo va bien, mostrar el mensaje como éxito, pero en rojo (alerta de error)
            redirectAttributes.addFlashAttribute("mensaje1", "No se puede eliminar el paciente, ya que está relacionado con otras tablas, como la tabla 'pacientes'.");
        } catch (Exception e) {
            // En caso de error, mostramos el mensaje de error
            redirectAttributes.addFlashAttribute("mensaje1",
                    "No se puede eliminar el paciente, ya que está relacionado con otras tablas, como la tabla 'pacientes'.");
        }
        return "redirect:/pacientes/list";
    }





}
