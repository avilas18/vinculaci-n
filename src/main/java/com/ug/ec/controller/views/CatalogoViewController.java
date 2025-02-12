package com.ug.ec.controller.views;
import com.ug.ec.dto.catalogo.CatalogoDto;
import com.ug.ec.service.CatalogoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/catalogos")
public class CatalogoViewController {

    @Autowired
    private CatalogoService catalogoService;

    @GetMapping("/formCatalogo")
    public String formCatalogo(Model model) {
        model.addAttribute("tipo", "formcatalogo");
        model.addAttribute("title", "Formulario de Catalogo");
        model.addAttribute("headerTitle", "Gestionar Catalogo");
        model.addAttribute("content", "/catalogo/formCatalogo :: content");
        return "layout";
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
        List<CatalogoDto> catalogos = catalogoService.getAll();

        model.addAttribute("headers", headers);
        model.addAttribute("rows", catalogos);

        return "layout";
    }

}
