package com.ug.ec.views;

import com.ug.ec.pojos.establecimiento.EstablecimientoSaveDTO;
import com.ug.ec.pojos.nacionalidadetnica.NacionalidadEtnicaDTO;
import com.ug.ec.pojos.nacionalidadetnica.NacionalidadEtnicaSaveDTO;
import com.ug.ec.service.CantonService;
import com.ug.ec.service.NacionalidadEtnicaService;
import com.ug.ec.service.PuebloService;
import com.ug.ec.service.RolService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/nacionalidades_etnicas")
public class NacionalidadEtnicaViewController {
    @Autowired
    private NacionalidadEtnicaService clientService;

    @Autowired
    private CantonService cantonService;

    @Autowired
    private PuebloService puebloService;

    @GetMapping("/formNacionalidades")
    public String NacionalidadesForm(Model model) {
        model.addAttribute("tipo", "formnacionalidades");
        model.addAttribute("title", "Formulario Nacionalidades etnicas");
        model.addAttribute("headerTitle", "Gestionar Nacionalidades etnicas");
        model.addAttribute("content", "Nacionalidades/formNacionalidades :: content");
        model.addAttribute("cantones", cantonService.getAll());


        return "layout/layout";
    }

    @GetMapping("/listnacionalidades")
    public String getAllNacionalidadesEtnicas(Model model) {
        // Cabeceras de la tabla establecimiento
        model.addAttribute("tipo", "nacionalidadeslist");
        model.addAttribute("title", "Nacionalidades");
        model.addAttribute("headerTitle", "Consultar Nacionalidades Etnicas");

        List<String> headers = List.of("ID", "nombreNacionalidadEtnica", "Estado","pueblo");

        List<NacionalidadEtnicaDTO> nacionalidades_etnicas = clientService.getAll();

        model.addAttribute("headers", headers);
        model.addAttribute("rows", nacionalidades_etnicas);


        model.addAttribute("pueblos", puebloService.getAll());


        return "layout/layout";

    }

//    @PostMapping(value = "/form")
//    public String createPersona(@ModelAttribute PersonaDto personaDto, Model model) {
//        ResponseEntity<PersonaDto> response = personaController.createPersona(personaDto);
//
//        PersonaDto persona = response.getBody();
//
//        model.addAttribute("persona", persona);
//
//        return "redirect:/personas/list";
//
//    }

    @PostMapping("/modal/guardar")
    public String create(@ModelAttribute NacionalidadEtnicaSaveDTO dto, RedirectAttributes redirectAttributes) {
        NacionalidadEtnicaDTO etnia =  clientService.create(dto);

        redirectAttributes.addFlashAttribute("selectedEtnia", etnia);

        return "redirect:/pacientes/formPacientes";
    }

    @PostMapping("/guardar")
    public String create(@ModelAttribute NacionalidadEtnicaSaveDTO nacionalidadEtnicaSaveDTO)   {
        clientService.create(nacionalidadEtnicaSaveDTO);
        return "redirect:/nacionalidades_etnicas/listnacionalidades";
    }
}
