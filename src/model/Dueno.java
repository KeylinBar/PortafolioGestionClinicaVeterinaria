/**
 * Representa al dueño de una o varias mascotas registradas en la clinica
 */
package model;
public class Dueno extends Persona {

    private String direccion;
    private String correo;

    /**
     * Constructor de la clase Dueno
     * @param direccion Dirección de residencia.
     * @param correo Correo electrónico.
     */

    public Dueno(int id, String nombre, String telefono, String direccion, String correo) {
        super(id, nombre, telefono);
        this.direccion = direccion;
        this.correo = correo;
    }

    /**
     * Getters
     */

    public String getDireccion() {
        return direccion;
    }

    public String getCorreo() {
        return correo;
    }

    /**
     * Setters
     */

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    /**
     * muestra la informacion del Dueño
     */
    @Override
    public String mostrarInformacion() {
        return "Dueño: " + getNombre() +
                "\nID: " + getId() +
                "\nTeléfono: " + getTelefono() +
                "\nDirección: " + direccion +
                "\nCorreo: " + correo;
    }
}
