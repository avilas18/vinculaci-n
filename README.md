# SGFcitaMedica

**Sistema de Agendamiento de Citas Médicas** desarrollado con Spring Boot para facilitar la gestión de citas médicas en la Fundación **Caminando Juntos**.

## Tabla de Contenidos
1. [Descripción](#descripción)
2. [Requisitos](#requisitos)
3. [Instalación](#instalación)
4. [Uso](#uso)
5. [Características](#características)
6. [Contribuciones](#contribuciones)

## Descripción

SGBcitaMedica es una aplicación desarrollada en **Spring Boot** que permite:
- Registrar pacientes, médicos y horarios.
- Gestionar citas médicas de forma eficiente.
- Consultar reportes y estadísticas relacionadas con las citas.

## Requisitos

- **Java 17** o superior.
- **Maven** para la gestión de dependencias.
- **MySQL** como base de datos relacional.
- Un IDE como IntelliJ IDEA, Eclipse o VSCode configurado para Java.

## Instalación

1. Clona el repositorio:

   ```bash
   git clone https://github.com/fundacioncj/SGBcitaMedica.git
   cd SGBcitaMedica

2. Configura la base de datos en el archivo application.properties

    ```bash
   spring.datasource.url=jdbc:mysql://localhost:3306/sg_cita_medica
   spring.datasource.username=root
   spring.datasource.password=root
   
   spring.jpa.show-sql=true
   spring.jpa.hibernate.ddl-auto=update
   
   spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQLDialect

3. Compila y ejecuta el proyecto