/**
 * representa la clinica veterinaria
 */
package model;
import java.util.ArrayList;
public class ClinicaVeterinaria {

    private String nombre;
    private String direccion;
    // Agregación
    private ArrayList<Dueno> duenos;
    private ArrayList<Mascota> mascotas;
    private ArrayList<Veterinario> veterinarios;
    private ArrayList<Cita> citas;

    /**
     * constructor de la clinica
     */

    public ClinicaVeterinaria(String nombre, String direccion) {

        this.nombre = nombre;
        this.direccion = direccion;

        duenos = new ArrayList<>();
        mascotas = new ArrayList<>();
        veterinarios = new ArrayList<>();
        citas = new ArrayList<>();
    }

    /**
     * getters
     */

    public String getNombre() {
        return nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public ArrayList<Dueno> getDuenos() {
        return duenos;
    }

    public ArrayList<Mascota> getMascotas() {
        return mascotas;
    }

    public ArrayList<Veterinario> getVeterinarios() {
        return veterinarios;
    }

    public ArrayList<Cita> getCitas() {
        return citas;
    }

    /**
     * Registra un nuevo dueño.
     * @param dueno Dueño que se desea registrar.
     */

    public void agregarDueno(Dueno dueno) {
        duenos.add(dueno);
    }

    /**
     * Registra una nueva mascota.
     * @param mascota model.Mascota que se desea registrar.
     */

    public void agregarMascota(Mascota mascota) {
        mascotas.add(mascota);
    }

    /**
     * Registra un nuevo veterinario.
     * @param veterinario model.Veterinario que se desea registrar.
     */

    public void agregarVeterinario(Veterinario veterinario) {
        veterinarios.add(veterinario);
    }

    /**
     * Agenda una nueva cita.
     * @param cita model.Cita que se desea registrar.
     */

    public void agregarCita(Cita cita) {
        citas.add(cita);
    }

    /**
     * Muestra todas las mascotas registradas.
     */

    public void mostrarMascotas() {

        System.out.println("===== MASCOTAS REGISTRADAS =====");

        for (Mascota mascota : mascotas) {
            System.out.println(mascota);
            System.out.println("------------------------------");
        }
    }

    /**
     * Muestra todos los veterinarios registrados.
     */

    public void mostrarVeterinarios() {

        System.out.println("===== VETERINARIOS =====");

        for (Veterinario veterinario : veterinarios) {
            System.out.println(veterinario.mostrarInformacion());
            System.out.println("------------------------------");
        }
    }

    /**
     * Muestra todas las citas registradas.
     */

    public void mostrarCitas() {

        System.out.println("===== CITAS =====");

        for (Cita cita : citas) {
            System.out.println(cita);
            System.out.println("------------------------------");
        }
    }
}
