import dao.DuenoDAO;
import model.Dueno;

import java.util.List;

public class PruebaDuenoDAO {

    public static void main(String[] args) {

        DuenoDAO duenoDAO = new DuenoDAO();

        List<Dueno> duenos = duenoDAO.listarTodos();

        System.out.println("===== DUEÑOS DESDE MYSQL =====");

        for (Dueno dueno : duenos) {
            System.out.println(dueno.mostrarInformacion());
            System.out.println("------------------------------");
        }
    }
}
