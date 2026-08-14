import controller.ClinicaController;
import model.ClinicaVeterinaria;

/**
 * Clase principal del sistema de gestión
 * de la Clínica Veterinaria.
 */
public class Main {

    public static void main(String[] args) throws Exception {

        // Crear el modelo principal.
        ClinicaVeterinaria clinica =
                new ClinicaVeterinaria(
                        "Clínica Veterinaria Patitas Felices",
                        "San José, Costa Rica"
                );

        // Crear el controlador.
        ClinicaController controller =
                new ClinicaController(clinica);

        // Cargar los datos desde MySQL.
        controller.cargarDatos();

        // Mostrar la información mediante la vista.
        controller.mostrarInformacion();
    }
}