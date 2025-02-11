package com.ug.ec.controller.views;

import com.ug.ec.controller.apis.ProveedorController;
import com.ug.ec.dto.proveedor.ProveedorDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/proveedores")
public class ProveedorViewController {
    @Autowired
    private ProveedorController proveedorController;

    @GetMapping("/formProveedor")
    public String formProveedor(Model model) {
        model.addAttribute("tipo", "formProveedor");
        model.addAttribute("title", "Proveedor");
        model.addAttribute("headerTitle", "Formulario Proveedores");

        return "layout"; // Se renderiza el layout principal
    }


    @GetMapping("/listproveedor")
    public String getAllProveedores(Model model) {
        // Cabeceras de la tabla establecimiento
        model.addAttribute("tipo", "proveedorlist");
        model.addAttribute("title", "Proveedor");
        model.addAttribute("headerTitle", "Consultar Proveedor");
        List<String> headers = List.of("ID", "Nombre", "ruc", "Direccion", "Celular", "Telefono", "Condiciones", "Fecha creación", "fecha modificación");

        ResponseEntity<List<ProveedorDto>> response = proveedorController.getAllProveedores();
        List<ProveedorDto> proveedores = response.getBody();
        List<ProveedorDto> personasValue = new ArrayList<>();


        model.addAttribute("headers", headers);
        model.addAttribute("rows", proveedores);

        return "layout";

    }
}