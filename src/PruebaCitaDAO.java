import dao.CitaDAO;
import model.Cita;

import java.util.List;

public class PruebaCitaDAO {

    public static void main(String[] args) {

        CitaDAO citaDAO = new CitaDAO();

        List<Cita> citas = citaDAO.listarTodos();

        System.out.println("===== CITAS DESDE MYSQL =====");

        for (Cita cita : citas) {
            System.out.println(cita);
            System.out.println("------------------------------");
        }
    }
}
