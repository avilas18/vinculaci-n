    package com.ug.ec.config;

    import org.springframework.beans.factory.annotation.Value;
    import org.springframework.context.annotation.Configuration;

    @Configuration
    public class ApiUrlsConfig {

        private static String apiBaseUrl;  // Variable estática para la base URL

        @Value("${api.base-url}")
        public void setApiBaseUrl(String apiBaseUrl) {
            ApiUrlsConfig.apiBaseUrl = apiBaseUrl;  // Asignamos el valor a la variable estática
        }

        // URLs estáticas para las diferentes APIs
        public static final String API_PROVINCIAS_URL = apiBaseUrl + "/api/provincias";
        public static final String API_PERSONAS_URL = apiBaseUrl + "/api/personas";
        public static final String API_ESTABLECIMIENTOS_URL = apiBaseUrl + "/api/establecimientos";
        public static final String API_PUEBLOS_URL = apiBaseUrl + "/api/pueblos";  // URL de pueblos
        public static final String API_CITAMEDICA_URL = apiBaseUrl + "/api/citamedica";  // URL de CitaMedica
        public static final String API_CATALOGOS_URL = apiBaseUrl + "/api/catalogos";  // URL de Catalogos
        public static final String API_CANTONES_URL = apiBaseUrl + "/api/cantones";  // URL de Cantones
        public static final String API_PARROQUIAS_URL = apiBaseUrl + "/api/parroquias";  // URL de Cantones
        public static final String API_AGENDACITAMEDICA_URL = apiBaseUrl + "/api/agendamiento-citas";  // URL de Cantones
        public static final String API_EXPEDIENTEDIAGNOSTICO_URL = apiBaseUrl + "/api/expediente-diagnosticos";  // URL de Cantones
        public static final String API_EXPEDIENTE_URL = apiBaseUrl + "/api/expedientes";  // URL de Cantones
        public static final String API_MEDICAMENTOSSOTCK_URL = apiBaseUrl + "/api/stocks-medicamentos";  // URL de Cantones
        public static final String API_MEDICAMENTOS_URL = apiBaseUrl + "/api/medicamentos";  // URL de Cantones
        public static final String API_MEDICOS_URL = apiBaseUrl + "/api/medicos";  // URL de Cantones
        public static final String API_NACIONALIDADES_ETNICAS_URL = apiBaseUrl + "/api/nacionalidades-etnicas";  // URL de Cantones
        public static final String API_PACIENTES_URL = apiBaseUrl + "/api/pacientes";  // URL de Cantones
        public static final String API_PROVEEDORES_URL = apiBaseUrl + "/api/proveedores";  // URL de Cantones
        public static final String API_RECETAS_URL = apiBaseUrl + "/api/recetas";  // URL de Cantones
        public static final String API_REGISTROS_ADMISION_URL = apiBaseUrl + "/api/registros-admisiones";  // URL de Cantones
        public static final String API_ROLES_URL = apiBaseUrl + "/api/roles";  // URL de Cantones



    }
