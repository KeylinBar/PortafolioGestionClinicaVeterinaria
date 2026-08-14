/**
 * Representa al dueño de una o varias mascotas registradas en la clinica
 */
package model;
import exception.DatosInvalidosException;
public class Dueno extends Persona {

    private String direccion;
    private String correo;

    /**
     * Constructor de la clase Dueno
     * @param direccion Dirección de residencia.
     * @param correo Correo electrónico.
     */

    public Dueno(int id, String nombre, String telefono, String direccion, String correo)
        throws DatosInvalidosException{

        super(id, nombre, telefono);
        if (direccion == null || direccion.trim().isEmpty()) {
            throw new DatosInvalidosException("La dirección no puede estar vacío.");
        }
        if (correo == null || correo.trim().isEmpty()) {
            throw new DatosInvalidosException("El correo no puede estar vacío.");
        }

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

    public void setDireccion(String direccion)
            throws DatosInvalidosException {
        if (direccion == null || direccion.trim().isEmpty()){
            throw new DatosInvalidosException("La dirección no puede estar vacía.");
        }

        this.direccion = direccion;
    }

    public void setCorreo(String correo)
            throws DatosInvalidosException {

        if (correo == null || correo.trim().isEmpty()) {
            throw new DatosInvalidosException("El correo no puede estar vacío.");
        }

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
