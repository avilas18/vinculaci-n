package com.ug.ec.controller.views;

import com.ug.ec.controller.apis.MedicamentoStockController;
import com.ug.ec.dto.medicamento_stock.MedicamentoStockDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/medicamentos_stock")
public class MedicamentoStockViewController {
    @Autowired
    private MedicamentoStockController medicamentoStockController;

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


        ResponseEntity<List<MedicamentoStockDto>> response = medicamentoStockController.getAllMedicamentosStocks();
        List<MedicamentoStockDto> medicamentos_stock = response.getBody();
        List<MedicamentoStockDto> personasValue = new ArrayList<>();

        model.addAttribute("headers", headers);
        model.addAttribute("rows", medicamentos_stock);

        return "layout";

    }

}
