/**
 * representa un tratamiento aplicado a la mascota durante la consulta
 */
package model;
import java.time.LocalDate;
public class Tratamiento {
    private int id;
    private String descripcion;
    private String medicamento;
    private LocalDate fecha;

    /**
     * constructor de la clase model.Tratamiento
     * @param descripcion Descripción del tratamiento realizado.
     * @param medicamento Medicamento recetado.
     * @param fecha Fecha en la que se realizó el tratamiento.
     */

    public Tratamiento(int id,String descripcion, String medicamento,LocalDate fecha){
        this.id = id;
        this.descripcion = descripcion;
        this.medicamento = medicamento;
        this.fecha = fecha;
    }

    /**
     * getters
     */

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

    /**
     * setters
     */

    public void setId(int id) {
        this.id = id;
    }
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    public void setMedicamento(String medicamento) {
        this.medicamento = medicamento;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    /**
     * devuelve la informacion del tratamiento
     * @return Informacion del tratmiento
     */

    @Override
    public String toString() {
        return "Tratamiento" +
                "\nID: " + id +
                "\nDescripcion: " + descripcion +
                "\nMedicamento: " + medicamento +
                "\nFecha: " + fecha;
    }
}
