/**
 * representa el historial medico de la mascota
 */
package model;
import java.util.ArrayList;
public class HistorialMedico {
    private ArrayList<Tratamiento> tratamientos;

    /**
     * constructor de la clase
     * inicializa la lista de tratamientos
     */

    public HistorialMedico(){
        tratamientos = new ArrayList<>();
    }

    /**
     * agrega un tratamiento al historial medico
     * @param tratamiento model.Tratamiento que se desea registrar
     */

    public void agregarTratamiento(Tratamiento tratamiento) {
        tratamientos.add(tratamiento);
    }

    /**
     * devuelve la lista de tratamientos registrados
     * @return lsita de tratamientos.
     */

    public ArrayList<Tratamiento> getTratamientos() {
        return tratamientos;
    }

    /**
     * muestra todos los tratamientos registrados en el historial
     */

    public void mostrarHistorial() {
        if (tratamientos.isEmpty()) {
            System.out.println("No hay tratamientos registrados");
            return;
        }

        System.out.println("==== HISTORIAL MÉDICO ====");

        for (Tratamiento tratamiento: tratamientos) {
            System.out.println(tratamiento);
            System.out.println("___________________________");
        }
    }
}
