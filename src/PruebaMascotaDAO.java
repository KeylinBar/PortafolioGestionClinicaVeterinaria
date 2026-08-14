import dao.MascotaDAO;
import model.Mascota;

import java.util.List;

public class PruebaMascotaDAO {

    public static void main(String[] args) {

        MascotaDAO mascotaDAO = new MascotaDAO();

        List<Mascota> mascotas = mascotaDAO.listarTodos();

        System.out.println("===== MASCOTAS DESDE MYSQL =====");

        for (Mascota mascota : mascotas) {
            System.out.println(mascota);
            System.out.println("------------------------------");
        }
    }
}
