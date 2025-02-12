package com.ug.ec.controller.views;
import com.ug.ec.controller.apis.CatalogoController;
import com.ug.ec.dto.catalogo.CatalogoDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;
import java.util.ArrayList;

@Controller
@RequestMapping("/catalogos")
public class CatalogoViewController {

    @Autowired
    private CatalogoController catalogoController;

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
        ResponseEntity<List<CatalogoDto>> response = catalogoController.getAllCatalogos();
        List<CatalogoDto> catalogos = response.getBody();
        List<CatalogoDto> catalogosValue = new ArrayList<>();

        model.addAttribute("headers", headers);
        model.addAttribute("rows", catalogos);

        return "layout";
    }
    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("tipo", "catalogoform");
        model.addAttribute("title", "Crear Catálogo");
        model.addAttribute("headerTitle", "Crear Nuevo Catálogo");
        model.addAttribute("catalogo", new CatalogoDto()); // Se pasa un objeto vacío para binding
        return "layout"; // Asegúrate de que "layout" pueda renderizar fragmentos dinámicos
    }

}
