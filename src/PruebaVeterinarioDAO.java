import dao.VeterinarioDAO;
import model.Veterinario;

import java.util.List;

public class PruebaVeterinarioDAO {

    public static void main(String[] args) {

        VeterinarioDAO veterinarioDAO = new VeterinarioDAO();

        List<Veterinario> veterinarios = veterinarioDAO.listarTodos();

        System.out.println("===== VETERINARIOS DESDE MYSQL =====");

        for (Veterinario veterinario : veterinarios) {
            System.out.println(veterinario.mostrarInformacion());
            System.out.println("------------------------------");
        }
    }
}