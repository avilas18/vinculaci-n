package com.ug.ec.views;

import com.ug.ec.pojos.barrio.BarrioDTO;
import com.ug.ec.pojos.barrio.BarrioSaveDTO;
import com.ug.ec.service.BarrioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/barrios")
public class BarrioView {
    @Autowired
    private BarrioService clientService;

    @PostMapping("/modal/guardar")
    public String create(@ModelAttribute BarrioSaveDTO dto, RedirectAttributes redirectAttributes) {
        BarrioDTO barrio =  clientService.create(dto);

        redirectAttributes.addFlashAttribute("selectedBarrio", barrio);

        return "redirect:/pacientes/formPacientes";

    }
}
