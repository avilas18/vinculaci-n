    package com.ug.ec.config;

    import org.springframework.context.annotation.Configuration;

    @Configuration
    public class ApiRoutes {
        public static final String LOGIN = "/login";
        public static final String PROVINCIAS = "/api/provincias";
        public static final String PERSONAS = "/api/personas";
        public static final String ESTABLECIMIENTOS = "/api/establecimientos";
        public static final String PUEBLOS = "/api/pueblos";  // URL de pueblos
        public static final String CITAS_MEDICAS = "/api/citas-medicas";  // URL de CitaMedica
        public static final String CATALOGOS = "/api/catalogos";  // URL de Catalogos
        public static final String CANTONES = "/api/cantones";  // URL de Cantones
        public static final String PARROQUIAS = "/api/parroquias";  // URL de Cantones
        public static final String AGENDA_CITA_MEDICAS = "/api/agendamiento-citas";  // URL de Cantones
        public static final String EXPEDIENTE_DIAGNOSTICOS = "/api/expediente-diagnosticos";  // URL de Cantones
        public static final String EXPEDIENTE = "/api/expedientes";  // URL de Cantones
        public static final String MEDICAMENTOS_STOCK = "/api/stocks-medicamentos";  // URL de Cantones
        public static final String MEDICAMENTOS = "/api/medicamentos";  // URL de Cantones
        public static final String MEDICOS = "/api/medicos";  // URL de Cantones
        public static final String NACIONALIDADES_ETNICAS = "/api/nacionalidades-etnicas";  // URL de Cantones
        public static final String PACIENTES = "/api/pacientes";  // URL de Cantones
        public static final String PROVEEDORES = "/api/proveedores";  // URL de Cantones
        public static final String RECETAS = "/api/recetas";  // URL de Cantones
        public static final String REGISTRO_ADMISIONES = "/api/registros-admisiones";  // URL de Cantones
        public static final String ROLES = "/api/roles";  // URL de Cantones

        //Se agregaron apis adicionales faltantes
        public static final String BARRIOS = "/api/barrios";
        public static final String AUTOIDENTIFICACION_ETNICA = "/api/auto-identidad-etnicas";
        public static final String CONTACTO = "/api/contactos";
        public static final String DETALLE_RECETA = "/api/detalle-recetas";
        public static final String EMPLEADOS = "/api/empleados";
        public static final String USUARIOS = "/api/usuarios";
        public static final String REGISTROCAMBIO = "/api/registros-cambios";
        public static final String PERMISOS = "/api/permisos";
        public static final String DETALLE_CATALOGO = "/api/permisos";


    }
