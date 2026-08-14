package dao;

import database.ConexionBD;
import exception.DatosInvalidosException;
import model.Veterinario;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO encargado de gestionar los datos de los veterinarios
 * en la base de datos.
 */
public class VeterinarioDAO implements DAO<Veterinario> {

    @Override
    public void guardar(Veterinario veterinario) {

        String sql = "INSERT INTO veterinarios " +
                "(id, nombre, telefono, especialidad, anios_experiencia) " +
                "VALUES (?, ?, ?, ?, ?)";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement statement = conexion.prepareStatement(sql)) {

            statement.setInt(1, veterinario.getId());
            statement.setString(2, veterinario.getNombre());
            statement.setString(3, veterinario.getTelefono());
            statement.setString(4, veterinario.getEspecialidad());
            statement.setInt(5, veterinario.getAniosExperiencia());

            statement.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Error al guardar el veterinario: "
                    + e.getMessage());
        }
    }

    @Override
    public Veterinario buscarPorId(int id) {

        String sql = "SELECT * FROM veterinarios WHERE id = ?";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement statement = conexion.prepareStatement(sql)) {

            statement.setInt(1, id);

            try (ResultSet resultado = statement.executeQuery()) {

                if (resultado.next()) {

                    return new Veterinario(
                            resultado.getInt("id"),
                            resultado.getString("nombre"),
                            resultado.getString("telefono"),
                            resultado.getString("especialidad"),
                            resultado.getInt("anios_experiencia")
                    );
                }
            }

        } catch (SQLException | DatosInvalidosException e) {
            System.out.println("Error al buscar el veterinario: "
                    + e.getMessage());
        }

        return null;
    }

    @Override
    public void actualizar(Veterinario veterinario) {

        String sql = "UPDATE veterinarios SET " +
                "nombre = ?, " +
                "telefono = ?, " +
                "especialidad = ?, " +
                "anios_experiencia = ? " +
                "WHERE id = ?";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement statement = conexion.prepareStatement(sql)) {

            statement.setString(1, veterinario.getNombre());
            statement.setString(2, veterinario.getTelefono());
            statement.setString(3, veterinario.getEspecialidad());
            statement.setInt(4, veterinario.getAniosExperiencia());
            statement.setInt(5, veterinario.getId());

            statement.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Error al actualizar el veterinario: "
                    + e.getMessage());
        }
    }

    @Override
    public void eliminar(int id) {

        String sql = "DELETE FROM veterinarios WHERE id = ?";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement statement = conexion.prepareStatement(sql)) {

            statement.setInt(1, id);

            statement.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Error al eliminar el veterinario: "
                    + e.getMessage());
        }
    }

    @Override
    public List<Veterinario> listarTodos() {

        List<Veterinario> veterinarios = new ArrayList<>();

        String sql = "SELECT * FROM veterinarios";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement statement = conexion.prepareStatement(sql);
             ResultSet resultado = statement.executeQuery()) {

            while (resultado.next()) {

                Veterinario veterinario = new Veterinario(
                        resultado.getInt("id"),
                        resultado.getString("nombre"),
                        resultado.getString("telefono"),
                        resultado.getString("especialidad"),
                        resultado.getInt("anios_experiencia")
                );

                veterinarios.add(veterinario);
            }

        } catch (SQLException | DatosInvalidosException e) {
            System.out.println("Error al listar los veterinarios: "
                    + e.getMessage());
        }

        return veterinarios;
    }
}