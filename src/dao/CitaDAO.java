package dao;

import database.ConexionBD;
import exception.DatosInvalidosException;
import model.Cita;
import model.Mascota;
import model.Veterinario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO encargado de gestionar los datos de las citas
 * en la base de datos.
 */
public class CitaDAO implements DAO<Cita> {

    @Override
    public void guardar(Cita cita) {

        String sql = "INSERT INTO citas " +
                "(id, fecha, motivo, mascota_id, veterinario_id) " +
                "VALUES (?, ?, ?, ?, ?)";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement statement = conexion.prepareStatement(sql)) {

            statement.setInt(1, cita.getId());
            statement.setDate(2, Date.valueOf(cita.getFecha()));
            statement.setString(3, cita.getMotivo());
            statement.setInt(4, cita.getMascota().getId());
            statement.setInt(5, cita.getVeterinario().getId());

            statement.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Error al guardar la cita: "
                    + e.getMessage());
        }
    }

    @Override
    public Cita buscarPorId(int id) {

        String sql = "SELECT * FROM citas WHERE id = ?";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement statement = conexion.prepareStatement(sql)) {

            statement.setInt(1, id);

            try (ResultSet resultado = statement.executeQuery()) {

                if (resultado.next()) {

                    MascotaDAO mascotaDAO = new MascotaDAO();
                    VeterinarioDAO veterinarioDAO = new VeterinarioDAO();

                    Mascota mascota = mascotaDAO.buscarPorId(
                            resultado.getInt("mascota_id")
                    );

                    Veterinario veterinario = veterinarioDAO.buscarPorId(
                            resultado.getInt("veterinario_id")
                    );

                    if (mascota == null || veterinario == null) {
                        return null;
                    }

                    return new Cita(
                            resultado.getInt("id"),
                            resultado.getDate("fecha").toLocalDate(),
                            resultado.getString("motivo"),
                            mascota,
                            veterinario
                    );
                }
            }

        } catch (SQLException | DatosInvalidosException e) {
            System.out.println("Error al buscar la cita: "
                    + e.getMessage());
        }

        return null;
    }

    @Override
    public void actualizar(Cita cita) {

        String sql = "UPDATE citas SET " +
                "fecha = ?, " +
                "motivo = ?, " +
                "mascota_id = ?, " +
                "veterinario_id = ? " +
                "WHERE id = ?";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement statement = conexion.prepareStatement(sql)) {

            statement.setDate(1, Date.valueOf(cita.getFecha()));
            statement.setString(2, cita.getMotivo());
            statement.setInt(3, cita.getMascota().getId());
            statement.setInt(4, cita.getVeterinario().getId());
            statement.setInt(5, cita.getId());

            statement.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Error al actualizar la cita: "
                    + e.getMessage());
        }
    }

    @Override
    public void eliminar(int id) {

        String sql = "DELETE FROM citas WHERE id = ?";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement statement = conexion.prepareStatement(sql)) {

            statement.setInt(1, id);

            statement.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Error al eliminar la cita: "
                    + e.getMessage());
        }
    }

    @Override
    public List<Cita> listarTodos() {

        List<Cita> citas = new ArrayList<>();

        String sql = "SELECT * FROM citas";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement statement = conexion.prepareStatement(sql);
             ResultSet resultado = statement.executeQuery()) {

            while (resultado.next()) {

                MascotaDAO mascotaDAO = new MascotaDAO();
                VeterinarioDAO veterinarioDAO = new VeterinarioDAO();

                Mascota mascota = mascotaDAO.buscarPorId(
                        resultado.getInt("mascota_id")
                );

                Veterinario veterinario = veterinarioDAO.buscarPorId(
                        resultado.getInt("veterinario_id")
                );

                if (mascota != null && veterinario != null) {

                    Cita cita = new Cita(
                            resultado.getInt("id"),
                            resultado.getDate("fecha").toLocalDate(),
                            resultado.getString("motivo"),
                            mascota,
                            veterinario
                    );

                    citas.add(cita);
                }
            }

        } catch (SQLException | DatosInvalidosException e) {
            System.out.println("Error al listar las citas: "
                    + e.getMessage());
        }

        return citas;
    }
}