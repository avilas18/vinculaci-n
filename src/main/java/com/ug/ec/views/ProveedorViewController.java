package com.ug.ec.views;

import com.ug.ec.pojos.proveedor.*;
import com.ug.ec.service.ProveedorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/proveedores")
public class ProveedorViewController {
    @Autowired
    private ProveedorService clientService;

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
        List<String> headers = List.of("ID", "Nombre Proveedor", "RUC", "Dirección", "Celular", "Ciudad", "Correo", "Telefono Vendedor", "Condiciones de Entrega");


        List<ProveedorDTO> proveedores = clientService.getAll();


        model.addAttribute("headers", headers);
        model.addAttribute("rows", proveedores);

        return "layout";

    }
}