package model;

import exception.DatosInvalidosException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Representa el historial médico de una mascota.
 * Mantiene los tratamientos asociados a la mascota.
 */
public class HistorialMedico {

    private final List<Tratamiento> tratamientos;

    /**
     * Constructor del historial médico.
     */
    public HistorialMedico() {
        tratamientos = new ArrayList<>();
    }

    /**
     * Agrega un tratamiento al historial.
     *
     * @param tratamiento tratamiento que se desea registrar.
     * @throws DatosInvalidosException si el tratamiento es nulo.
     */
    public void agregarTratamiento(Tratamiento tratamiento)
            throws DatosInvalidosException {

        if (tratamiento == null) {
            throw new DatosInvalidosException(
                    "No se puede agregar un tratamiento nulo.");
        }

        tratamientos.add(tratamiento);
    }

    /**
     * Devuelve los tratamientos registrados.
     *
     * Se devuelve una lista no modificable para proteger
     * el encapsulamiento de la clase.
     *
     * @return lista de tratamientos.
     */
    public List<Tratamiento> getTratamientos() {
        return Collections.unmodifiableList(tratamientos);
    }

    /**
     * Muestra los tratamientos registrados.
     */
    public void mostrarHistorial() {

        if (tratamientos.isEmpty()) {
            System.out.println("No hay tratamientos registrados.");
            return;
        }

        System.out.println("==== HISTORIAL MÉDICO ====");

        for (Tratamiento tratamiento : tratamientos) {
            System.out.println(tratamiento);
            System.out.println("---------------------------");
        }
    }
}