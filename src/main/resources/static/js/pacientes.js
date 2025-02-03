// Función para consumir datos desde la API y renderizarlos
async function loadPacientes() {
    try {
        const response = await fetch('/api/paciente/users');
        if (!response.ok) throw new Error('Error al obtener los datos');
        const pacientes = await response.json();

        const pacientesTable = document.getElementById('pacientesTableBody');
        pacientesTable.innerHTML = ''; // Limpiar contenido previo

        // Insertar cada paciente como una fila de la tabla
        pacientes.forEach(paciente => {
            // Datos del Paciente DTO
            const id = paciente.id;
            const nombre = paciente.primerNombre;
            const cedula = paciente.cedula;
            const barrio = paciente.nombreBarrio;
            const nacionalidadEtnica = paciente.nombreNacionalidadEtnica;

            const row = `<tr>
                <td>${ id }</td>
                <td>${ nombre }</td>
                <td>${ cedula }</td>
                <td>${ barrio }</td>
                <td>${ nacionalidadEtnica }</td>
            </tr>`;
            pacientesTable.innerHTML += row;
        });
    } catch (error) {
        console.error('Error:', error);
    }
}

// Cargar pacientes al cargar la página
document.addEventListener('DOMContentLoaded', loadPacientes);
