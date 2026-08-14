package model;

import exception.DatosInvalidosException;

/**
 * Clase abstracta que representa una persona dentro
 * del sistema de la clínica veterinaria.
 */
public abstract class Persona {

    private int id;
    private String nombre;
    private String telefono;

    /**
     * Constructor de la clase Persona.
     *
     * @param id identificador de la persona.
     * @param nombre nombre completo.
     * @param telefono número telefónico.
     * @throws DatosInvalidosException si algún dato es inválido.
     */
    public Persona(int id, String nombre, String telefono)
            throws DatosInvalidosException {

        validarDatos(id, nombre, telefono);

        this.id = id;
        this.nombre = nombre;
        this.telefono = telefono;
    }

    /**
     * Valida los datos básicos de una persona.
     */
    private void validarDatos(int id, String nombre, String telefono)
            throws DatosInvalidosException {

        if (id <= 0) {
            throw new DatosInvalidosException(
                    "El ID debe ser mayor que cero.");
        }

        if (nombre == null || nombre.trim().isEmpty()) {
            throw new DatosInvalidosException(
                    "El nombre no puede estar vacío.");
        }

        if (telefono == null || telefono.trim().isEmpty()) {
            throw new DatosInvalidosException(
                    "El teléfono no puede estar vacío.");
        }
    }

    /**
     * Getters
     */

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    /**
     * Setters
     */

    public void setId(int id) throws DatosInvalidosException {
        if (id <= 0) {
            throw new DatosInvalidosException(
                    "El ID debe ser mayor que cero.");
        }

        this.id = id;
    }

    public void setNombre(String nombre)
            throws DatosInvalidosException {

        if (nombre == null || nombre.trim().isEmpty()) {
            throw new DatosInvalidosException(
                    "El nombre no puede estar vacío.");
        }

        this.nombre = nombre;
    }

    public void setTelefono(String telefono)
            throws DatosInvalidosException {

        if (telefono == null || telefono.trim().isEmpty()) {
            throw new DatosInvalidosException(
                    "El teléfono no puede estar vacío.");
        }

        this.telefono = telefono;
    }

    /**
     * Método que será
     * implementado por las clases hijas
     *
     * @return información de la persona.
     */
    public abstract String mostrarInformacion();
}