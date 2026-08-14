/**
 * representa al veterinario que atenderá a la mascota en la cita
 */
package model;
import exception.DatosInvalidosException;
public class Veterinario extends Persona {

    private String especialidad;
    private int aniosExperiencia;

    /**
     * Comstrcutor de la clase model.Veterinario
     * @param especialidad Área de especialización.
     * @param aniosExperiencia Años de experiencia profesional.
     */

    public Veterinario(int id, String nombre, String telefono, String especialidad, int aniosExperiencia)
        throws DatosInvalidosException {
        super(id, nombre, telefono);

        if (especialidad == null || especialidad.trim().isEmpty()){
            throw new DatosInvalidosException("La especialidad no puede estar vacía.");
        }

        if (aniosExperiencia < 0 ) {
            throw new DatosInvalidosException("Los años de experiencia no pueden ser negativos");
        }

        this.especialidad = especialidad;
        this.aniosExperiencia = aniosExperiencia;
    }

    /**
     * getters
     */

    public String getEspecialidad() {
        return especialidad;
    }

    public int getAniosExperiencia() {
        return aniosExperiencia;
    }

    /**
     * setters
     */

    public void setEspecialidad(String especialidad)
            throws DatosInvalidosException {

        if (especialidad == null || especialidad.trim().isEmpty()) {
            throw new DatosInvalidosException(
                    "La especialidad no puede estar vacía.");
        }

        this.especialidad = especialidad;
    }

    public void setAniosExperiencia(int aniosExperiencia)
            throws DatosInvalidosException {

        if (aniosExperiencia < 0) {
            throw new DatosInvalidosException(
                    "Los años de experiencia no pueden ser negativos.");
        }

        this.aniosExperiencia = aniosExperiencia;
    }

    /**
     * muestra la informacion del model.Veterinario
     * @return Informacion del veterinario
     */
    @Override
    public String mostrarInformacion() {
        return "Veterinario: " +
                "\nNombre: " + getNombre() +
                "\nID: " + getId() +
                "\nTeléfono: " + getTelefono() +
                "\nEspecialidad: " + especialidad +
                "\nAños de experiencia: " + aniosExperiencia;
    }
}
