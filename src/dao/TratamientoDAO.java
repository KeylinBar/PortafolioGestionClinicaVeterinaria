package dao;

import database.ConexionBD;
import exception.DatosInvalidosException;
import model.Tratamiento;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO encargado de gestionar los datos de los tratamientos
 * en la base de datos.
 */
public class TratamientoDAO implements DAO<Tratamiento> {

    @Override
    public void guardar(Tratamiento tratamiento) {

        String sql = "INSERT INTO tratamientos " +
                "(id, descripcion, medicamento, fecha) " +
                "VALUES (?, ?, ?, ?)";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement statement = conexion.prepareStatement(sql)) {

            statement.setInt(1, tratamiento.getId());
            statement.setString(2, tratamiento.getDescripcion());
            statement.setString(3, tratamiento.getMedicamento());
            statement.setDate(4, Date.valueOf(tratamiento.getFecha()));

            statement.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Error al guardar el tratamiento: "
                    + e.getMessage());
        }
    }

    @Override
    public Tratamiento buscarPorId(int id) {

        String sql = "SELECT * FROM tratamientos WHERE id = ?";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement statement = conexion.prepareStatement(sql)) {

            statement.setInt(1, id);

            try (ResultSet resultado = statement.executeQuery()) {

                if (resultado.next()) {

                    return new Tratamiento(
                            resultado.getInt("id"),
                            resultado.getString("descripcion"),
                            resultado.getString("medicamento"),
                            resultado.getDate("fecha").toLocalDate()
                    );
                }
            }

        } catch (SQLException | DatosInvalidosException e) {
            System.out.println("Error al buscar el tratamiento: "
                    + e.getMessage());
        }

        return null;
    }

    @Override
    public void actualizar(Tratamiento tratamiento) {

        String sql = "UPDATE tratamientos SET " +
                "descripcion = ?, " +
                "medicamento = ?, " +
                "fecha = ? " +
                "WHERE id = ?";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement statement = conexion.prepareStatement(sql)) {

            statement.setString(1, tratamiento.getDescripcion());
            statement.setString(2, tratamiento.getMedicamento());
            statement.setDate(3, Date.valueOf(tratamiento.getFecha()));
            statement.setInt(4, tratamiento.getId());

            statement.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Error al actualizar el tratamiento: "
                    + e.getMessage());
        }
    }

    @Override
    public void eliminar(int id) {

        String sql = "DELETE FROM tratamientos WHERE id = ?";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement statement = conexion.prepareStatement(sql)) {

            statement.setInt(1, id);

            statement.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Error al eliminar el tratamiento: "
                    + e.getMessage());
        }
    }

    @Override
    public List<Tratamiento> listarTodos() {

        List<Tratamiento> tratamientos = new ArrayList<>();

        String sql = "SELECT * FROM tratamientos";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement statement = conexion.prepareStatement(sql);
             ResultSet resultado = statement.executeQuery()) {

            while (resultado.next()) {

                Tratamiento tratamiento = new Tratamiento(
                        resultado.getInt("id"),
                        resultado.getString("descripcion"),
                        resultado.getString("medicamento"),
                        resultado.getDate("fecha").toLocalDate()
                );

                tratamientos.add(tratamiento);
            }

        } catch (SQLException | DatosInvalidosException e) {
            System.out.println("Error al listar los tratamientos: "
                    + e.getMessage());
        }

        return tratamientos;
    }
}