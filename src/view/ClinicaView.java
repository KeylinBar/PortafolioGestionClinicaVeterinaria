package view;

import model.Cita;
import model.ClinicaVeterinaria;
import model.Mascota;
import model.Tratamiento;
import model.Veterinario;

import java.util.List;

/**
 * Vista del sistema de gestión de la clínica veterinaria.
 *
 * Se encarga únicamente de mostrar información
 * al usuario mediante la consola.
 */
public class ClinicaView {

    /**
     * Muestra los datos principales de la clínica.
     */
    public void mostrarClinica(ClinicaVeterinaria clinica) {

        System.out.println("\n========== CLÍNICA ==========");
        System.out.println(clinica.getNombre());
        System.out.println(clinica.getDireccion());
    }

    /**
     * Muestra los veterinarios registrados.
     */
    public void mostrarVeterinarios(
            List<Veterinario> veterinarios) {

        System.out.println("\n===== VETERINARIOS =====");

        if (veterinarios.isEmpty()) {
            System.out.println(
                    "No hay veterinarios registrados."
            );
            return;
        }

        for (Veterinario veterinario : veterinarios) {

            System.out.println(
                    veterinario.mostrarInformacion()
            );

            System.out.println("------------------------------");
        }
    }

    /**
     * Muestra las mascotas registradas.
     */
    public void mostrarMascotas(
            List<Mascota> mascotas) {

        System.out.println("\n===== MASCOTAS REGISTRADAS =====");

        if (mascotas.isEmpty()) {
            System.out.println(
                    "No hay mascotas registradas."
            );
            return;
        }

        for (Mascota mascota : mascotas) {

            System.out.println(mascota);

            System.out.println("------------------------------");
        }
    }

    /**
     * Muestra las citas registradas.
     */
    public void mostrarCitas(
            List<Cita> citas) {

        System.out.println("\n===== CITAS =====");

        if (citas.isEmpty()) {
            System.out.println(
                    "No hay citas registradas."
            );
            return;
        }

        for (Cita cita : citas) {

            System.out.println(cita);

            System.out.println("------------------------------");
        }
    }

    /**
     * Muestra los tratamientos obtenidos
     * desde MySQL.
     */
    public void mostrarTratamientos(
            List<Tratamiento> tratamientos) {

        System.out.println(
                "\n===== TRATAMIENTOS DESDE MYSQL ====="
        );

        if (tratamientos.isEmpty()) {
            System.out.println(
                    "No hay tratamientos registrados."
            );
            return;
        }

        for (Tratamiento tratamiento : tratamientos) {

            System.out.println(tratamiento);

            System.out.println("------------------------------");
        }
    }
}
