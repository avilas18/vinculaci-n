package com.ug.ec.controller.form;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
@Controller
public class ProveedorFormController {
    @GetMapping("/proveedor/formProveedor")
    public String formProveedor(Model model) {
        model.addAttribute("tipo", "formProveedor");
        model.addAttribute("title", "Proveedor");
        model.addAttribute("headerTitle", "Formulario Proveedores");

        return "layout"; // Se renderiza el layout principal
    }

}
