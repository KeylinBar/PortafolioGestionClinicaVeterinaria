/**
 * Clase asbtracta que sirve como base para Dueño y Vterinario
 */
package model;
public abstract class Persona {

    private int id;
    private String nombre;
    private String telefono;

    /**
     * Contructor de la clase model.Persona
     * @param id
     * @param nombre
     * @param telefono
     */

    public Persona(int id, String nombre, String telefono) {
        this.id = id;
        this.nombre = nombre;
        this.telefono = telefono;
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

    public void setId(int id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public abstract String mostrarInformacion();
}
