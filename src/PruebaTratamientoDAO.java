import dao.TratamientoDAO;
import model.Tratamiento;

import java.util.List;

public class PruebaTratamientoDAO {

    public static void main(String[] args) {

        TratamientoDAO tratamientoDAO = new TratamientoDAO();

        List<Tratamiento> tratamientos = tratamientoDAO.listarTodos();

        System.out.println("===== TRATAMIENTOS DESDE MYSQL =====");

        for (Tratamiento tratamiento : tratamientos) {
            System.out.println(tratamiento);
            System.out.println("------------------------------");
        }
    }
}