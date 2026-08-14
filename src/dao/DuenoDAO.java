package dao;

import database.ConexionBD;
import exception.DatosInvalidosException;
import model.Dueno;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO encargado de gestionar los datos de los dueños
 * mediante la base de datos MySQL.
 */
public class DuenoDAO implements DAO<Dueno> {

    @Override
    public void guardar(Dueno dueno) {

        String sql = """
                INSERT INTO duenos
                (id, nombre, telefono, direccion, correo)
                VALUES (?, ?, ?, ?, ?)
                """;

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, dueno.getId());
            sentencia.setString(2, dueno.getNombre());
            sentencia.setString(3, dueno.getTelefono());
            sentencia.setString(4, dueno.getDireccion());
            sentencia.setString(5, dueno.getCorreo());

            sentencia.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Error al guardar el dueño: " + e.getMessage());
        }
    }

    @Override
    public Dueno buscarPorId(int id) {

        String sql = "SELECT * FROM duenos WHERE id = ?";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, id);

            ResultSet resultado = sentencia.executeQuery();

            if (resultado.next()) {

                try {
                    return new Dueno(
                            resultado.getInt("id"),
                            resultado.getString("nombre"),
                            resultado.getString("telefono"),
                            resultado.getString("direccion"),
                            resultado.getString("correo")
                    );

                } catch (DatosInvalidosException e) {
                    System.out.println(
                            "Los datos del dueño almacenados en la BD son inválidos: "
                                    + e.getMessage()
                    );
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al buscar el dueño: " + e.getMessage());
        }

        return null;
    }

    @Override
    public void actualizar(Dueno dueno) {

        String sql = """
                UPDATE duenos
                SET nombre = ?,
                    telefono = ?,
                    direccion = ?,
                    correo = ?
                WHERE id = ?
                """;

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setString(1, dueno.getNombre());
            sentencia.setString(2, dueno.getTelefono());
            sentencia.setString(3, dueno.getDireccion());
            sentencia.setString(4, dueno.getCorreo());
            sentencia.setInt(5, dueno.getId());

            sentencia.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Error al actualizar el dueño: " + e.getMessage());
        }
    }

    @Override
    public void eliminar(int id) {

        String sql = "DELETE FROM duenos WHERE id = ?";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, id);

            sentencia.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Error al eliminar el dueño: " + e.getMessage());
        }
    }

    @Override
    public List<Dueno> listarTodos() {

        List<Dueno> duenos = new ArrayList<>();

        String sql = "SELECT * FROM duenos";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql);
             ResultSet resultado = sentencia.executeQuery()) {

            while (resultado.next()) {

                try {

                    Dueno dueno = new Dueno(
                            resultado.getInt("id"),
                            resultado.getString("nombre"),
                            resultado.getString("telefono"),
                            resultado.getString("direccion"),
                            resultado.getString("correo")
                    );

                    duenos.add(dueno);

                } catch (DatosInvalidosException e) {
                    System.out.println(
                            "Se encontró un dueño con datos inválidos: "
                                    + e.getMessage()
                    );
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al listar los dueños: " + e.getMessage());
        }

        return duenos;
    }
}