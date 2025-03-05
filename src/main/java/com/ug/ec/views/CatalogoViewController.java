package com.ug.ec.views;

import com.ug.ec.pojos.catalogo.*;
import com.ug.ec.service.CatalogoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/catalogos")
public class CatalogoViewController {

    @Autowired
    private CatalogoService clientService;

    @GetMapping("/formCatalogo")
    public String formCatalogo(Model model) {
        model.addAttribute("tipo", "formcatalogo");
        model.addAttribute("title", "Formulario de Catalogo");
        model.addAttribute("headerTitle", "Gestionar Catalogo");
        model.addAttribute("content", "/catalogo/formCatalogo :: content");
        return "layout";
    }

    @PostMapping("/guardar")
    public String createCatalogo(@ModelAttribute CatalogoSaveDTO catalogoSaveDTO) {
        clientService.create(catalogoSaveDTO);
        return "redirect:/catalogos/listcatalogo";
    }


    @GetMapping("/listcatalogo")
    public String getAllCatalogos(Model model) {
        //Configuración de la vista
        model.addAttribute("tipo", "catalogolist");
        model.addAttribute("title", "Catalogos");
        model.addAttribute("headerTitle", "Consultar Catalogos");

        //Cabeceras de la tabla
        List<String> headers = List.of("ID", "Nombre del Catálogo", "Estado", "Fecha de Creación", "Fecha de Modificación");

        //Obtener datos del API
        List<CatalogoDTO> catalogos = clientService.getAll();

        model.addAttribute("headers", headers);
        model.addAttribute("rows", catalogos);

        return "layout";
    }

}
