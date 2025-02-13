package com.ug.ec.views;

import com.ug.ec.pojos.canton.CantonCreateDto;
import com.ug.ec.pojos.canton.CantonDto;
import com.ug.ec.pojos.parroquia.ParroquiaCreateDto;
import com.ug.ec.pojos.parroquia.ParroquiaDto;
import com.ug.ec.pojos.persona.PersonaDto;
import com.ug.ec.pojos.provincia.ProvinciaDto;
//import com.ug.ec.exception.CustomException;
//import com.ug.ec.exception.CustomRuntimeException;
import com.ug.ec.service.ParroquiaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/parroquias")
public class ParroquiaViewController {
    @Autowired
    private ParroquiaService parroquiaService;

    @GetMapping("/formParroquia")
    public String ParroquiaForm(Model model) {
        model.addAttribute("tipo", "formparroquia");
        model.addAttribute("title", "Formulario Parroquia");
        model.addAttribute("headerTitle", "Gestionar Parroquias");
        model.addAttribute("content", "parroquia/formParroquia :: content");
        return "layout";
    }

//    @PostMapping("/guardar")
//    public String createParroquia(@ModelAttribute("parroquia") ParroquiaCreateDto parroquiaCreateDto) throws CustomException {
//        if (parroquiaCreateDto.getCanton() != null) {
//            ParroquiaDto parroquiaResponse = parroquiaService.create(parroquiaCreateDto);
//        }
//        return "redirect:/parroquias/listparroquia";  // Redirigir a la lista de parroquias
//    }

    @GetMapping("/listparroquia")
    public String getAllParroquias(Model model) {
        // Cabeceras de la tabla establecimiento
        model.addAttribute("tipo", "parroquialist");
        model.addAttribute("title", "Parroquia");
        model.addAttribute("headerTitle", "Consultar Parroquia");
        List<String> headers = List.of("ID", "Nombre", "Canton");

        List<ParroquiaDto> parroquias = parroquiaService.getAll();

        model.addAttribute("headers", headers);
        model.addAttribute("items", parroquias);  // Cambia de "rows" a "items"

        return "layout";
    }


}