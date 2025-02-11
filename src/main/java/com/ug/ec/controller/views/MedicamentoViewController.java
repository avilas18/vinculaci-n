package com.ug.ec.controller.views;

import com.ug.ec.controller.apis.MedicamentoController;
import com.ug.ec.dto.medicamento.MedicamentoDto;
import com.ug.ec.dto.provincia.ProvinciaDto;
import com.ug.ec.service.MedicamentoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/medicamentos")
public class MedicamentoViewController {
    @Autowired
    private MedicamentoService medicamentoService;

    @GetMapping("/formMedicamento")
    public String MedicamentoForm(Model model) {
        model.addAttribute("tipo", "formmedicamento");
        model.addAttribute("title", "Formulario de medicamentos");
        model.addAttribute("headerTitle", "Gestionar Medicamentos");
        model.addAttribute("content", "medicamento/formMedicamento :: content");
        return "layout";
    }

    @GetMapping("/listmedicamento")
    public String getAll(Model model) {
        // Cabeceras de la tabla Medicamento
        model.addAttribute("tipo", "medicamentolist");
        model.addAttribute("title", "Medicamentos");
        model.addAttribute("headerTitle", "Consultar Medicamentos");
        List<String> headers = List.of("ID", "NOMBRE", "DESCRIPCIÓN","PRECIO", "ID_PROVEEDOR");

        List<MedicamentoDto> medicamentos = medicamentoService.getAll();

        List<MedicamentoDto> personasValue = new ArrayList<>();

        model.addAttribute("headers", headers);
        model.addAttribute("rows", medicamentos);

        return "layout";

    }


}
