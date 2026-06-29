/**
 * representa la cita veterinaria para atender a la mascota
 */
package model;
import java.time.LocalDate;
public class Cita {

    private int id;
    private LocalDate fecha;
    private String motivo;
    //asociacion entre la cita, la mascota y el veterinario
    private Mascota mascota;
    private Veterinario veterinario;

    /**
     * constructor de la clase
     * @param id Identificador de la cita.
     * @param fecha Fecha de la cita.
     * @param motivo Motivo de la consulta.
     * @param mascota model.Mascota que será atendida.
     * @param veterinario model.Veterinario encargado de la atención.
     */

    public Cita(int id, LocalDate fecha, String motivo,
                Mascota mascota, Veterinario veterinario) {

        this.id = id;
        this.fecha = fecha;
        this.motivo = motivo;
        this.mascota = mascota;
        this.veterinario = veterinario;
    }

    public int getId() {
        return id;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public String getMotivo() {
        return motivo;
    }

    public Mascota getMascota() {
        return mascota;
    }

    public Veterinario getVeterinario() {
        return veterinario;
    }


    public void setId(int id) {
        this.id = id;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }


    /**
     * Registra un tratamiento en el historial médico de la mascota.
     * @param tratamiento model.Tratamiento aplicado durante la consulta.
     */

    public void registrarTratamiento(Tratamiento tratamiento) {
        mascota.getHistorialMedico().agregarTratamiento(tratamiento);
    }

    /**
     * Devuelve la información de la cita.
     * @return Información de la cita.
     */

    @Override
    public String toString() {
        return "Cita" +
                "\nID: " + id +
                "\nFecha: " + fecha +
                "\nMotivo: " + motivo +
                "\nmodel.Mascota: " + mascota.getNombre() +
                "\nmodel.Veterinario: " + veterinario.getNombre();
    }

}
