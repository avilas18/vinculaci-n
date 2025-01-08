package com.ug.ec.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
@Slf4j
public class DashboardController {

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        String content="dashboard :: content";
        model.addAttribute("content",content);
        model.addAttribute("tipo", "dashboard");
        return "layout";
    }

    @GetMapping("/personas/form")
    public String personaForm(Model model) {
        model.addAttribute("tipo", "personas");
        model.addAttribute("title", "Formulario Persona");
        model.addAttribute("headerTitle", "Gestionar Persona");
        model.addAttribute("content", "personas/form :: content");
        return "layout";
    }




//    @GetMapping("/personas/list")
//    public String listarPersonas(Model model) {
//        // Cabeceras de la tabla
//        model.addAttribute("tipo", "personalist");
//        model.addAttribute("title", "Persoan");
//        model.addAttribute("headerTitle", "Consultar Persona");
//        List<String> headers = List.of("ID", "Nombre", "Apellido", "Email");
//
//        // Filas de datos
//        List<List<String>> rows = List.of(
//                List.of("1", "Juan", "Pérez", "juan.perez@example.com"),
//                List.of("2", "María", "López", "maria.lopez@example.com"),
//                List.of("3", "Carlos", "García", "carlos.garcia@example.com"),
//                List.of("4", "Juan1", "Pérez", "juan1.perez@example.com"),
//                List.of("5", "María1", "López", "maria1.lopez@example.com"),
//                List.of("6", "Carlos1", "García", "carlos1.garcia@example.com"),
//                List.of("7", "Juan2", "Pérez", "juan2.perez@example.com"),
//                List.of("8", "María2", "López", "maria2.lopez@example.com"),
//                List.of("9", "Carlos2", "García", "carlos2.garcia@example.com"),
//                List.of("10", "Juan3", "Pérez", "juan3.perez@example.com"),
//                List.of("11", "María3", "López", "maria3.lopez@example.com"),
//                List.of("12", "Carlos3", "García", "carlos3.garcia@example.com")
//        );
//
//        model.addAttribute("headers", headers);
//        model.addAttribute("rows", rows);
//
//        return "layout";
//    }

//    @GetMapping("/establecimiento/listEstablecimiento")
//    public String listarEstablecimientos(Model model) {
//        // Cabeceras de la tabla de establecimiento
//        model.addAttribute("tipo", "establecimientolist");
//        model.addAttribute("title", "Establecimiento");
//        model.addAttribute("headerTitle", "Consultar Establecimiento");
//        List<String> headers = List.of("ID", "Institución", "Establecimiento","Código único", "fecha creación");
//
//        // Filas de datos Establecimiento.
//        List<List<String>> rows = List.of(
//                List.of("1", "Hospital Central", "Clínica Los Ángeles", "HCA12345", "2024-01-15"),
//                List.of("2", "Centro de Salud Norte", "Unidad Médica Familiar", "CSN67890", "2024-02-10"),
//                List.of("3", "Hospital Regional", "Clínica Vida", "HRG54321", "2024-03-05"),
//                List.of("4", "Instituto Oncológico", "Centro Esperanza", "ION98765", "2024-04-20"),
//                List.of("5", "Clínica Especialidades", "Consultorio Vital", "CEV11223", "2024-05-30")
//        );
//
//        model.addAttribute("headersesta", headers);
//        model.addAttribute("rowsesta", rows);
//
//        return "layout";
//    }

//    @GetMapping("/medico/listMedico")
//    public String listarMedicos(Model model) {
//        // Cabeceras de la tabla de Medicos
//        model.addAttribute("tipo", "medicolist");
//        model.addAttribute("title", "Medicos");
//        model.addAttribute("headerTitle", "Consultar Medicos");
//        List<String> headers = List.of("ID", "Especialidad", "Fecha creación","Fecha modificación", "firma", "Sello");
//
//        // Filas de datos de Medico
//        List<List<String>> rows = List.of(
//                List.of("1", "Cardiología", "2024-01-01", "2024-06-15", "Dr. Juan Pérez", "Sello A"),
//                List.of("2", "Pediatría", "2024-02-10", "2024-07-20", "Dra. María López", "Sello B"),
//                List.of("3", "Neurología", "2024-03-05", "2024-08-12", "Dr. Carlos García", "Sello C"),
//                List.of("4", "Dermatología", "2024-04-22", "2024-09-30", "Dra. Ana Martínez", "Sello D"),
//                List.of("5", "Oftalmología", "2024-05-18", "2024-10-25", "Dr. Luis Rodríguez", "Sello E")
//        );
//
//        model.addAttribute("headersmedic", headers);
//        model.addAttribute("rowsmedic", rows);
//
//        return "layout";
//    }

    @GetMapping("/productos/form")
    public String productoForm(Model model) {
        model.addAttribute("tipo", "productos");
        model.addAttribute("title", "Formulario Producto");
        model.addAttribute("headerTitle", "Gestionar Producto");
        model.addAttribute("content", "productos/form :: content");
        return "layout";
    }

    @GetMapping("/pacientes/formPacientes")
    public String personaPacienteForm(Model model) {
        model.addAttribute("tipo", "formpaciente");
        model.addAttribute("title", "Formulario Paciente");
        model.addAttribute("headerTitle", "Gestionar Paciente");
        model.addAttribute("content", "pacientes/formPacientes :: content");

        return "layout";
    }

    @GetMapping("/establecimiento/formEstablecimiento")
    public String formEstablecimiento(Model model) {
        model.addAttribute("tipo", "formestablecimiento");
        model.addAttribute("title", "Formulario Establecimiento");
        model.addAttribute("headerTitle", "Gestionar Establecimiento");
        model.addAttribute("content", "establecimiento/formEstablecimiento :: content");
        return "layout";
    }

    @GetMapping("/medico/formMedico")
    public String formMedico(Model model) {
        model.addAttribute("tipo", "formmedico");
        model.addAttribute("title", "Formulario de Medicos");
        model.addAttribute("headerTitle", "Gestionar Medicos");
        model.addAttribute("content", "medico/formMedico :: content");
        return "layout";
    }

    @GetMapping("/rol/formRoles")
    public String RolForm (Model model) {
        model.addAttribute("tipo", "formrol");
        model.addAttribute("title", "Formulario Rol");
        model.addAttribute("headerTitle", "Gestionar Rol");
        model.addAttribute("content", "rol/formRoles :: content");
        return "layout";
    }



//    @GetMapping("/roles/list")
//    public String listarRoles(Model model) {
//        // Cabeceras de la tabla
//        model.addAttribute("tipo", "roleslist");
//        model.addAttribute("title", "Roles");
//        model.addAttribute("headerTitle", "Consultar Roles");
//        List<String> headers = List.of("ID", "Nombre del Rol", "Descripción", "Fecha de Creación", "Fecha de Modificación");
//
//        // Filas de datos (roles para médicos y empleados)
//        List<List<String>> rows = List.of(
//                // Roles para médicos
//                List.of("1", "Cardiólogo", "Especialista en enfermedades del corazón y vasos sanguíneos", "2024-01-15 09:00", "2024-02-20 14:30"),
//                List.of("2", "Pediatra", "Especialista en salud infantil", "2024-01-18 10:15", "2024-03-10 11:45"),
//                List.of("3", "Dermatólogo", "Especialista en enfermedades de la piel", "2024-02-05 08:00", "2024-03-05 16:00"),
//                List.of("4", "Neurólogo", "Especialista en el sistema nervioso", "2024-02-10 13:30", "2024-02-25 17:00"),
//                List.of("5", "Ginecólogo", "Especialista en salud femenina", "2024-01-22 11:30", "2024-03-01 09:30"),
//                // Roles para empleados
//                List.of("6", "Recepcionista", "Encargado de atender a los pacientes y gestionar citas", "2024-01-10 07:45", "2024-03-10 12:30"),
//                List.of("7", "Enfermero", "Brinda asistencia médica básica a los pacientes", "2024-01-12 09:30", "2024-02-25 15:00"),
//                List.of("8", "Técnico de Laboratorio", "Realiza análisis clínicos y pruebas de laboratorio", "2024-01-20 08:45", "2024-02-28 10:15"),
//                List.of("9", "Administrador", "Supervisa y organiza las operaciones del hospital", "2024-02-15 10:00", "2024-03-01 14:00"),
//                List.of("10", "Auxiliar de Limpieza", "Mantiene las instalaciones limpias y seguras", "2024-01-25 07:30", "2024-03-10 16:45")
//        );
//
//        model.addAttribute("headers", headers);
//        model.addAttribute("rows", rows);
//
//        return "layout";
//    }


    @GetMapping("/provincia/formProvincia")
    public String formProvincia(Model model) {
        model.addAttribute("tipo", "formprovincia");
        model.addAttribute("title", "Formulario Provincia");
        model.addAttribute("headerTitle", "Gestionar Localidad");
        model.addAttribute("content", "provincia/formProvincia :: content");
        return "layout";
    }

//    @GetMapping("/provincias/list")
//    public String listarProvincias(Model model) {
//        // Cabeceras de la tabla
//        model.addAttribute("tipo", "provinciaslist");
//        model.addAttribute("title", "Provincias");
//        model.addAttribute("headerTitle", "Consultar Provincias");
//
//        // Filas de datos (provincias ejemplo)
//        List<String> headers = List.of("ID", "Nombre de la Provincia", "Estado");
//        List<List<String>> rows = List.of(
//                List.of("1", "Pichincha", "Activo"),
//                List.of("2", "Azuay", "Inactivo"),
//                List.of("3", "Guayas", "Activo"),
//                List.of("4", "Loja", "Activo"),
//                List.of("5", "Manabí", "Inactivo"),
//                List.of("6", "El Oro", "Activo"),
//                List.of("7", "Imbabura", "Activo"),
//                List.of("8", "Carchi", "Inactivo")
//        );
//
//        model.addAttribute("headers", headers);
//        model.addAttribute("rows", rows);
//
//        return "layout";
//    }

    @GetMapping("/pueblo/formPueblo")
    public String formPueblo(Model model) {
        model.addAttribute("tipo", "formpueblo");
        model.addAttribute("title", "Formulario Pueblo");
        model.addAttribute("headerTitle", "Gestionar Pueblo");
        model.addAttribute("content", "pueblo/formPueblo :: content");
        return "layout";
    }

//    @GetMapping("/pueblos/list")
//    public String listarPueblos(Model model) {
//        // Cabeceras de la tabla
//        model.addAttribute("tipo", "puebloslist");
//        model.addAttribute("title", "Pueblos");
//        model.addAttribute("headerTitle", "Consultar Pueblos");
//
//        // Filas de datos (pueblos ejemplo)
//        List<String> headers = List.of("ID", "Nombre del Pueblo");
//        List<List<String>> rows = List.of(
//                List.of("1", "Chibuleo"),
//                List.of("2", "Huancavilca"),
//                List.of("3", "Karanki"),
//                List.of("4", "Kañari"),
//                List.of("5", "Kayambi"),
//                List.of("6", "Kisapincha"),
//                List.of("7", "Kitukara"),
//                List.of("8", "Manta"),
//                List.of("9", "Natabuela"),
//                List.of("10", "Otavalo"),
//                List.of("11", "Paltas"),
//                List.of("12", "Panzaleo")
//        );
//
//        model.addAttribute("headers", headers);
//        model.addAttribute("rows", rows);
//
//        return "layout";
//    }

    @GetMapping("/proveedor/formProveedor")
    public String formProveedor(Model model) {
        model.addAttribute("tipo", "formProveedor");
        model.addAttribute("title", "Proveedor");
        model.addAttribute("headerTitle", "Formulario Proveedores");

        return "layout"; // Se renderiza el layout principal
    }


    //@GetMapping("/proveedor/listProveedor")
    //public String listarProveedores(Model model) {
        // Cabeceras de la tabla de Proveedores
        //model.addAttribute("tipo", "proveedorList");
        //model.addAttribute("title", "Proveedor");
        //model.addAttribute("headerTitle", "Consultar Proveedores");
       // List<String> headers = List.of("ID", "NombreProveedor", "RUC", "Dirección", "Celular", "Ciudad", "Correo", "Teléfono Vendedor", "Condiciones Entrega", "Fecha Creación", "Fecha Modificación");

        // Filas de datos de Proveedores (ejemplos ficticios)
        //List<List<String>> rows = List.of(
                //List.of("1", "Proveedor A", "1234567890", "Av. Ejemplo 123", "987654321", "Ciudad A", "proveedorA@email.com", "123456789", "Entrega inmediata", "2024-01-01T10:00", "2024-06-15T15:30"),
                //List.of("2", "Proveedor B", "0987654321", "Av. Ficticia 456", "912345678", "Ciudad B", "proveedorB@email.com", "234567890", "Entrega 7 días", "2024-02-10T09:00", "2024-07-20T16:45"),
               // List.of("3", "Proveedor C", "5678901234", "Calle Real 789", "921234567", "Ciudad C", "proveedorC@email.com", "345678901", "Entrega 5 días", "2024-03-05T11:00", "2024-08-12T17:20"),
               // List.of("4", "Proveedor D", "6789012345", "Calle Ficticia 101", "932345678", "Ciudad D", "proveedorD@email.com", "456789012", "Entrega 10 días", "2024-04-22T14:00", "2024-09-30T18:50"),
               // List.of("5", "Proveedor E", "7890123456", "Av. Imaginaria 202", "943456789", "Ciudad E", "proveedorE@email.com", "567890123", "Entrega inmediata", "2024-05-18T12:30", "2024-10-25T19:40"),
                //List.of("6", "Proveedor F", "8901234567", "Calle Inventada 303", "954567890", "Ciudad F", "proveedorF@email.com", "678901234", "Entrega 3 días", "2024-06-10T08:00", "2024-11-12T20:15")
       // );

        //model.addAttribute("headers", headers);
        //model.addAttribute("rows", rows);

       //return "layout";
   // }


    //controlador de Catalogo
    @GetMapping("/catalogo/formCatalogo")
    public String formCatalogo(Model model) {
        model.addAttribute("tipo", "formcatalogo");
        model.addAttribute("title", "Formulario de Catalogo");
        model.addAttribute("headerTitle", "Gestionar Catalogo");
        model.addAttribute("content", "/catalogo/formCatalogo :: content");
        return "layout";
    }

    //controlador de lista de catalogo.
    //@GetMapping("/catalogo/listCatalogo")
    //public String listarCatalogos(Model model) {
        // Cabeceras de la tabla de Medicos
      //  model.addAttribute("tipo", "catalogolist");
        //model.addAttribute("title", "Catalogos");
        //model.addAttribute("headerTitle", "Consultar Catalogos");
        //List<String> headers = List.of("ID", "NombreCatalogo", "Fecha creación","Fecha modificación");

        // Filas de datos de Catalogo
        //List<List<String>> rows = List.of(
                //List.of("1", "Cardiología", "2024-01-01", "2024-06-15"),
                //List.of("2", "Pediatría", "2024-02-10", "2024-07-20"),
                //List.of("3", "Neurología", "2024-03-05", "2024-08-12"),
                //List.of("4", "Dermatología", "2024-04-22", "2024-09-30"),
                //List.of("5", "Oftalmología", "2024-05-18", "2024-10-25")
        //);

        //model.addAttribute("headers", headers);
        //model.addAttribute("rows", rows);

        //return "layout";
    //}

    //controlador de Cita medica
    @GetMapping("/citaMedica/formCitaMedica")
    public String formCitaMedica(Model model) {
        model.addAttribute("tipo", "formcita");
        model.addAttribute("title", "Formulario de Cita Medica");
        model.addAttribute("headerTitle", "Gestionar Cita Medica");
        model.addAttribute("content", "/citaMedica/formCitaMedica :: content");
        return "layout";
    }

    //controlador de lista de citas
    //@GetMapping("/citaMedica/listCitaMedica")
    //public String listarCitasMedicas(Model model) {
        // Cabeceras de la tabla de Medicos
      //  model.addAttribute("tipo", "citalist");
        //model.addAttribute("title", "Citas Medicas");
        //model.addAttribute("headerTitle", "Consultar Citas medicas");
        //List<String> headers = List.of("ID","Fecha cita","Motivo consulta");

        // Filas de datos de citas medicas
        //List<List<String>> rows = List.of(
          //      List.of("1", "2024-01-15", "Chequeo general"),
            //    List.of("2", "2024-02-20", "Dolor de cabeza persistente"),
              //  List.of("3", "2024-03-05", "Consulta de seguimiento"),
                //List.of("4", "2024-04-10", "Evaluación dermatológica"),
                //List.of("5", "2024-05-25", "Revisión oftalmológica")
        //);

        //model.addAttribute("headers", headers);
        //model.addAttribute("rows", rows);

        //return "layout";
    //}

    //controlador de Receta
    @GetMapping("/receta/formReceta")
    public String formReceta(Model model) {
        model.addAttribute("tipo", "formreceta");
        model.addAttribute("title", "Formulario de Recetas");
        model.addAttribute("headerTitle", "Gestionar Recetas");
        model.addAttribute("content", "/receta/formReceta :: content");
        return "layout";
    }

    //controlador de lista de Recetas
    /*@GetMapping("/receta/listReceta")
    public String listarRecetas(Model model) {
        // Cabeceras de la tabla de Medicos
        model.addAttribute("tipo", "recetalist");
        model.addAttribute("title", "Recetas");
        model.addAttribute("headerTitle", "Consultar Recetas");
        List<String> headers = List.of("ID","observaciones","indicaciones", "Fecha creación","Fecha modificación");

        // Filas de datos de recetas
        List<List<String>> rows = List.of(
                List.of("1", "Paciente estable, sin complicaciones.", "Tomar medicamento X cada 8 horas.", "2024-01-01", "2024-06-15"),
                List.of("2", "Se observa mejoría significativa.", "Evitar esfuerzos físicos.", "2024-02-10", "2024-07-20"),
                List.of("3", "Seguimiento necesario en un mes.", "Mantener dieta baja en sodio.", "2024-03-05", "2024-08-12"),
                List.of("4", "Lesión cutánea en proceso de cicatrización.", "Aplicar crema recetada dos veces al día.", "2024-04-22", "2024-09-30"),
                List.of("5", "Mejora de la visión tras el tratamiento.", "Continuar con gotas oftálmicas.", "2024-05-18", "2024-10-25")
        );

        model.addAttribute("headers", headers);
        model.addAttribute("rows", rows);

        return "layout";
    }
*/
    @GetMapping("/expediente/formExpedientes")
    public String ExpedienteForm(Model model) {
        model.addAttribute("tipo", "formexpediente");
        model.addAttribute("title", "Formulario Expediente");
        model.addAttribute("headerTitle", "Gestionar Expediente");
        model.addAttribute("content", "expediente/formExpedientes :: content");
        return "layout";
    }

    @GetMapping("/expedienteDiagnostico/formExpedienteDiagnostico")
    public String ExpedienteDiagnosticoForm(Model model) {
        model.addAttribute("tipo", "formexpedienteDiagnostico");
        model.addAttribute("title", "Formulario Expediente Diagnóstico");
        model.addAttribute("headerTitle", "Gestionar Expediente Diagnóstico");
        model.addAttribute("content", "expedienteDiagnostico/formExpedienteDiagnostico :: content");
        return "layout";
    }

    @GetMapping("/agendamientoCita/formAgendamientoCita")
    public String AgendamientoCitaForm(Model model) {
        model.addAttribute("tipo", "formagendamientoCita");
        model.addAttribute("title", "Formulario Agendamiento Cita");
        model.addAttribute("headerTitle", "Gestionar Agendamientos de Citas");
        model.addAttribute("content", "agendamientoCita/formAgendamientoCita :: content");
        return "layout";
    }

    @GetMapping("/medicamento/formMedicamento")
    public String MedicamentoForm(Model model) {
        model.addAttribute("tipo", "formmedicamento");
        model.addAttribute("title", "Formulario de medicamentos");
        model.addAttribute("headerTitle", "Gestionar Medicamentos");
        model.addAttribute("content", "medicamento/formMedicamento :: content");
        return "layout";
    }

    @GetMapping("/StockMedi/formStockMedicamento")
    public String StockMedicamentoForm(Model model) {
        model.addAttribute("tipo", "formstockmedicamento");
        model.addAttribute("title", "Formulario Stock Medicamento");
        model.addAttribute("headerTitle", "Gestionar Stock Medicamento");
        model.addAttribute("content", "StockMedi/formStockMedicamento :: content");
        return "layout";
    }

    @GetMapping("/Nacionalidades/formNacionalidades")
    public String NacionalidadesForm(Model model) {
        model.addAttribute("tipo", "formnacionalidades");
        model.addAttribute("title", "Formulario Nacionalidades etnicas");
        model.addAttribute("headerTitle", "Gestionar Nacionalidades etnicas");
        model.addAttribute("content", "Nacionalidades/formNacionalidades :: content");
        return "layout";
    }

    @GetMapping("/parroquia/formParroquia")
    public String ParroquiaForm(Model model) {
        model.addAttribute("tipo", "formparroquia");
        model.addAttribute("title", "Formulario Parroquia");
        model.addAttribute("headerTitle", "Gestionar Parroquias");
        model.addAttribute("content", "parroquia/formParroquia :: content");
        return "layout";
    }



}