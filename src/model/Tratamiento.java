package model;

import exception.DatosInvalidosException;
import java.time.LocalDate;

/**
 * Representa un tratamiento aplicado a una mascota
 * durante una consulta veterinaria.
 */
public class Tratamiento {

    private int id;
    private String descripcion;
    private String medicamento;
    private LocalDate fecha;

    /**
     * Constructor de Tratamiento.
     *
     * @param id identificador del tratamiento.
     * @param descripcion descripción del tratamiento.
     * @param medicamento medicamento utilizado o recetado.
     * @param fecha fecha del tratamiento.
     * @throws DatosInvalidosException si algún dato es inválido.
     */
    public Tratamiento(int id, String descripcion,
                       String medicamento, LocalDate fecha)
            throws DatosInvalidosException {

        validarDatos(id, descripcion, medicamento, fecha);

        this.id = id;
        this.descripcion = descripcion;
        this.medicamento = medicamento;
        this.fecha = fecha;
    }

    /**
     * Valida los datos del tratamiento.
     */
    private void validarDatos(int id, String descripcion,
                              String medicamento, LocalDate fecha)
            throws DatosInvalidosException {

        if (id <= 0) {
            throw new DatosInvalidosException(
                    "El ID del tratamiento debe ser mayor que cero.");
        }

        if (descripcion == null || descripcion.trim().isEmpty()) {
            throw new DatosInvalidosException(
                    "La descripción del tratamiento no puede estar vacía.");
        }

        if (medicamento == null || medicamento.trim().isEmpty()) {
            throw new DatosInvalidosException(
                    "El medicamento no puede estar vacío.");
        }

        if (fecha == null) {
            throw new DatosInvalidosException(
                    "La fecha del tratamiento no puede ser nula.");
        }
    }

    public int getId() {
        return id;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getMedicamento() {
        return medicamento;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setId(int id) throws DatosInvalidosException {

        if (id <= 0) {
            throw new DatosInvalidosException(
                    "El ID del tratamiento debe ser mayor que cero.");
        }

        this.id = id;
    }

    public void setDescripcion(String descripcion)
            throws DatosInvalidosException {

        if (descripcion == null || descripcion.trim().isEmpty()) {
            throw new DatosInvalidosException(
                    "La descripción no puede estar vacía.");
        }

        this.descripcion = descripcion;
    }

    public void setMedicamento(String medicamento)
            throws DatosInvalidosException {

        if (medicamento == null || medicamento.trim().isEmpty()) {
            throw new DatosInvalidosException(
                    "El medicamento no puede estar vacío.");
        }

        this.medicamento = medicamento;
    }

    public void setFecha(LocalDate fecha)
            throws DatosInvalidosException {

        if (fecha == null) {
            throw new DatosInvalidosException(
                    "La fecha no puede ser nula.");
        }

        this.fecha = fecha;
    }

    @Override
    public String toString() {
        return "Tratamiento" +
                "\nID: " + id +
                "\nDescripción: " + descripcion +
                "\nMedicamento: " + medicamento +
                "\nFecha: " + fecha;
    }
}