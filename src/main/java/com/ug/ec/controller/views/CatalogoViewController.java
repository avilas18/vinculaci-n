package com.ug.ec.controller.views;

import com.ug.ec.controller.apis.CatalogoController;
import com.ug.ec.dto.CatalogoDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/catalogo")
public class CatalogoViewController {
    @Autowired
    private CatalogoController catalogoController;


    @GetMapping("/listCatalago")
    public String getAllCatalogo(Model model) {
        // Cabeceras de la tabla catalogo
        model.addAttribute("tipo", "catalagolist");
        model.addAttribute("title", "Catalogos");
        model.addAttribute("headerTitle", "Consultar Catalogo");
        List<String> headers = List.of("ID", "Nombre", "Fecha creación", "Fecha modificación");


        ResponseEntity<List<CatalogoDto>> response = catalogoController.getAllCatalogo();
        List<CatalogoDto> catalogos = response.getBody();
        List<CatalogoDto> personasValue = new ArrayList<>();


        model.addAttribute("headers", headers);
        model.addAttribute("rows", catalogos);

        return "layout";

    }
}
