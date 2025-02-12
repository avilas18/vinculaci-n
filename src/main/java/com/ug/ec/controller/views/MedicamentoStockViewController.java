package com.ug.ec.controller.views;

import com.ug.ec.dto.medicamento_stock.MedicamentoStockDto;
import com.ug.ec.service.MedicamentoStockService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/medicamentos_stock")
public class MedicamentoStockViewController {
    @Autowired
    private MedicamentoStockService medicamentoStockService;

    @GetMapping("/formStockMedicamento")
    public String StockMedicamentoForm(Model model) {
        model.addAttribute("tipo", "formstockmedicamento");
        model.addAttribute("title", "Formulario Stock Medicamento");
        model.addAttribute("headerTitle", "Gestionar Stock Medicamento");
        model.addAttribute("content", "StockMedi/formStockMedicamento :: content");
        return "layout";
    }

    @GetMapping("/listmedicamentostock")
    public String getAllMedicamentosStocks(Model model) {
        // Cabeceras de la tabla Medicamento
        model.addAttribute("tipo", "medicamentostocklist");
        model.addAttribute("title", "MedicamentosStock");
        model.addAttribute("headerTitle", "Consultar Stock Medicamentos");
        List<String> headers = List.of("ID", "Nombre", "presentacion","concentracion", "Laboratorio fabricante",
                "fecha Fabricacion","fecha Caducidad","Lote","fecha Caducidad", "Registro sanitario","información extra",
                "Codigo", "Stock inicial", "Stock Actual","Ubicación", "Observaciones","fechaUltimaObservacion", "fechaProximaObservacion",
                "responsableIngreso", "idMedicamento");


        List<MedicamentoStockDto> medicamentos_stock = medicamentoStockService.getAll();

        model.addAttribute("headers", headers);
        model.addAttribute("rows", medicamentos_stock);

        return "layout";

    }

}
