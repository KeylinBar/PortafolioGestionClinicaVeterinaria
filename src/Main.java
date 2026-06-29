/**
 * clase principal del sistema de gestion de la Clinica Veterinaria
 */
import java.time.LocalDate;
import model.Cita;
import model.ClinicaVeterinaria;
import model.Dueno;
import model.Mascota;
import model.Tratamiento;
import model.Veterinario;
public class Main {
    public static void main(String[] args) {

        // Crear la clínica
        ClinicaVeterinaria clinica = new ClinicaVeterinaria(
                "Clínica Veterinaria Patitas Felices",
                "San José, Costa Rica");

        /**
         * registrar dueños
         */

        Dueno dueno1 = new Dueno(
                1,
                "María López",
                "8888-1111",
                "Heredia",
                "maria@email.com");

        Dueno dueno2 = new Dueno(
                2,
                "Carlos Rodríguez",
                "8888-2222",
                "Alajuela",
                "carlos@email.com");

        clinica.agregarDueno(dueno1);
        clinica.agregarDueno(dueno2);

        /**
         * registrar veteri8narios
         */

        Veterinario veterinario1 = new Veterinario(
                1,
                "Ana Pérez",
                "8888-3333",
                "Medicina General",
                8);

        Veterinario veterinario2 = new Veterinario(
                2,
                "Luis Mora",
                "8888-4444",
                "Cirugía",
                12);
        clinica.agregarVeterinario(veterinario1);
        clinica.agregarVeterinario(veterinario2);

        /**
         * registrar mascota
         */

        Mascota mascota1 = new Mascota(
                1,
                "Max",
                "Perro",
                "Golden Retriever",
                5,
                dueno1);

        Mascota mascota2 = new Mascota(
                2,
                "Michi",
                "Gato",
                "Siamés",
                3,
                dueno2);
        clinica.agregarMascota(mascota1);
        clinica.agregarMascota(mascota2);

        /**
         * registrar citas
         */

        Cita cita1 = new Cita(
                1,
                LocalDate.now(),
                "Vacunación",
                mascota1,
                veterinario1);

        Cita cita2 = new Cita(
                2,
                LocalDate.now(),
                "Revisión General",
                mascota2,
                veterinario2);
        clinica.agregarCita(cita1);
        clinica.agregarCita(cita2);

        /**
         * registrar tratamientos
         */

        Tratamiento tratamiento1 = new Tratamiento(
                1,
                "Aplicación de vacuna antirrábica",
                "Vacuna Antirrábica",
                LocalDate.now());

        Tratamiento tratamiento2 = new Tratamiento(
                2,
                "Control general y vitaminas",
                "Complejo vitamínico",
                LocalDate.now());
        cita1.registrarTratamiento(tratamiento1);
        cita2.registrarTratamiento(tratamiento2);

        /**
         * mostrar informacion
         */

        System.out.println("\n========== CLÍNICA ==========");
        System.out.println(clinica.getNombre());
        System.out.println(clinica.getDireccion());

        System.out.println("\n");
        clinica.mostrarVeterinarios();

        System.out.println("\n");
        clinica.mostrarMascotas();

        System.out.println("\n");
        clinica.mostrarCitas();

        System.out.println("\n===== HISTORIAL MÉDICO DE " +
                mascota1.getNombre().toUpperCase() + " =====");

        mascota1.getHistorialMedico().mostrarHistorial();

        System.out.println("\n===== HISTORIAL MÉDICO DE " +
                mascota2.getNombre().toUpperCase() + " =====");
        mascota2.getHistorialMedico().mostrarHistorial();
    }
}
