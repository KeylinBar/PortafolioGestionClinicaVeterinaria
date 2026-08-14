package model;

import exception.DatosInvalidosException;

/**
 * Representa una mascota registrada en la clínica veterinaria.
 *
 * Una mascota pertenece a un dueño y posee un historial médico.
 */
public class Mascota {

    private int id;
    private String nombre;
    private String especie;
    private String raza;
    private int edad;
    private Dueno dueno;

    // Composición:
    // el historial pertenece a la mascota y se crea junto con ella.
    private final HistorialMedico historialMedico;

    /**
     * Constructor de Mascota.
     *
     * @param id identificador de la mascota.
     * @param nombre nombre de la mascota.
     * @param especie especie.
     * @param raza raza.
     * @param edad edad en años.
     * @param dueno dueño de la mascota.
     * @throws DatosInvalidosException si algún dato es inválido.
     */
    public Mascota(int id, String nombre, String especie,
                   String raza, int edad, Dueno dueno)
            throws DatosInvalidosException {

        validarDatos(id, nombre, especie, raza, edad, dueno);

        this.id = id;
        this.nombre = nombre;
        this.especie = especie;
        this.raza = raza;
        this.edad = edad;
        this.dueno = dueno;

        // Composición.
        this.historialMedico = new HistorialMedico();
    }

    /**
     * Valida los datos de la mascota.
     */
    private void validarDatos(int id, String nombre,
                              String especie, String raza,
                              int edad, Dueno dueno)
            throws DatosInvalidosException {

        if (id <= 0) {
            throw new DatosInvalidosException(
                    "El ID de la mascota debe ser mayor que cero.");
        }

        if (nombre == null || nombre.trim().isEmpty()) {
            throw new DatosInvalidosException(
                    "El nombre de la mascota no puede estar vacío.");
        }

        if (especie == null || especie.trim().isEmpty()) {
            throw new DatosInvalidosException(
                    "La especie no puede estar vacía.");
        }

        if (raza == null || raza.trim().isEmpty()) {
            throw new DatosInvalidosException(
                    "La raza no puede estar vacía.");
        }

        if (edad < 0) {
            throw new DatosInvalidosException(
                    "La edad de la mascota no puede ser negativa.");
        }

        if (dueno == null) {
            throw new DatosInvalidosException(
                    "La mascota debe tener un dueño.");
        }
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getEspecie() {
        return especie;
    }

    public String getRaza() {
        return raza;
    }

    public int getEdad() {
        return edad;
    }

    public Dueno getDueno() {
        return dueno;
    }

    public HistorialMedico getHistorialMedico() {
        return historialMedico;
    }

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

    public void setEspecie(String especie)
            throws DatosInvalidosException {

        if (especie == null || especie.trim().isEmpty()) {
            throw new DatosInvalidosException(
                    "La especie no puede estar vacía.");
        }

        this.especie = especie;
    }

    public void setRaza(String raza)
            throws DatosInvalidosException {

        if (raza == null || raza.trim().isEmpty()) {
            throw new DatosInvalidosException(
                    "La raza no puede estar vacía.");
        }

        this.raza = raza;
    }

    public void setEdad(int edad)
            throws DatosInvalidosException {

        if (edad < 0) {
            throw new DatosInvalidosException(
                    "La edad no puede ser negativa.");
        }

        this.edad = edad;
    }

    public void setDueno(Dueno dueno)
            throws DatosInvalidosException {

        if (dueno == null) {
            throw new DatosInvalidosException(
                    "La mascota debe tener un dueño.");
        }

        this.dueno = dueno;
    }

    @Override
    public String toString() {

        return "Mascota" +
                "\nID: " + id +
                "\nNombre: " + nombre +
                "\nEspecie: " + especie +
                "\nRaza: " + raza +
                "\nEdad: " + edad +
                "\nDueño: " + dueno.getNombre();
    }
}