package model;

import exception.CitaNoDisponibleException;
import exception.DatosInvalidosException;
import java.time.LocalDate;

/**
 * Representa una cita veterinaria para atender a una mascota.
 *
 * Mantiene asociaciones con Mascota y Veterinario.
 */
public class Cita {

    private int id;
    private LocalDate fecha;
    private String motivo;
    private Mascota mascota;
    private Veterinario veterinario;

    /**
     * Constructor de Cita.
     *
     * @throws DatosInvalidosException si los datos son inválidos.
     */
    public Cita(int id, LocalDate fecha, String motivo,
                Mascota mascota, Veterinario veterinario)
            throws DatosInvalidosException {

        validarDatos(id, fecha, motivo, mascota, veterinario);

        this.id = id;
        this.fecha = fecha;
        this.motivo = motivo;
        this.mascota = mascota;
        this.veterinario = veterinario;
    }

    private void validarDatos(int id, LocalDate fecha,
                              String motivo, Mascota mascota,
                              Veterinario veterinario)
            throws DatosInvalidosException {

        if (id <= 0) {
            throw new DatosInvalidosException(
                    "El ID de la cita debe ser mayor que cero.");
        }

        if (fecha == null) {
            throw new DatosInvalidosException(
                    "La fecha de la cita no puede ser nula.");
        }

        if (motivo == null || motivo.trim().isEmpty()) {
            throw new DatosInvalidosException(
                    "El motivo de la cita no puede estar vacío.");
        }

        if (mascota == null) {
            throw new DatosInvalidosException(
                    "La cita debe tener una mascota.");
        }

        if (veterinario == null) {
            throw new DatosInvalidosException(
                    "La cita debe tener un veterinario.");
        }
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

    public void setId(int id) throws DatosInvalidosException {

        if (id <= 0) {
            throw new DatosInvalidosException(
                    "El ID debe ser mayor que cero.");
        }

        this.id = id;
    }

    public void setFecha(LocalDate fecha)
            throws DatosInvalidosException {

        if (fecha == null) {
            throw new DatosInvalidosException(
                    "La fecha no puede ser nula.");
        }

        this.fecha = fecha;
    }

    public void setMotivo(String motivo)
            throws DatosInvalidosException {

        if (motivo == null || motivo.trim().isEmpty()) {
            throw new DatosInvalidosException(
                    "El motivo no puede estar vacío.");
        }

        this.motivo = motivo;
    }

    /**
     * Registra un tratamiento en el historial médico
     * de la mascota asociada a la cita.
     *
     * @param tratamiento tratamiento aplicado.
     */
    public void registrarTratamiento(Tratamiento tratamiento)
            throws DatosInvalidosException {

        mascota.getHistorialMedico()
                .agregarTratamiento(tratamiento);
    }

    /**
     * Cambia la fecha de la cita verificando que
     * no corresponda a una fecha anterior.
     */
    public void reprogramar(LocalDate nuevaFecha)
            throws CitaNoDisponibleException {

        if (nuevaFecha == null) {
            throw new CitaNoDisponibleException(
                    "La nueva fecha no puede ser nula.");
        }

        if (nuevaFecha.isBefore(LocalDate.now())) {
            throw new CitaNoDisponibleException(
                    "No se puede reprogramar una cita para una fecha pasada.");
        }

        this.fecha = nuevaFecha;
    }

    @Override
    public String toString() {

        return "Cita" +
                "\nID: " + id +
                "\nFecha: " + fecha +
                "\nMotivo: " + motivo +
                "\nMascota: " + mascota.getNombre() +
                "\nVeterinario: " + veterinario.getNombre();
    }
}