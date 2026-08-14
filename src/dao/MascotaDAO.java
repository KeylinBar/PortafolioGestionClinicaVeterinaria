package dao;

import database.ConexionBD;
import exception.DatosInvalidosException;
import model.Dueno;
import model.Mascota;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO encargado de gestionar el acceso a los datos
 * de las mascotas mediante MySQL.
 */
public class MascotaDAO implements DAO<Mascota> {

    private final DuenoDAO duenoDAO;

    /**
     * Constructor.
     */
    public MascotaDAO() {
        duenoDAO = new DuenoDAO();
    }

    /**
     * Guarda una mascota en la base de datos.
     */
    @Override
    public void guardar(Mascota mascota) {

        String sql = """
                INSERT INTO mascotas
                (id, nombre, especie, raza, edad, dueno_id)
                VALUES (?, ?, ?, ?, ?, ?)
                """;

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, mascota.getId());
            sentencia.setString(2, mascota.getNombre());
            sentencia.setString(3, mascota.getEspecie());
            sentencia.setString(4, mascota.getRaza());
            sentencia.setInt(5, mascota.getEdad());
            sentencia.setInt(6, mascota.getDueno().getId());

            sentencia.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Error al guardar la mascota: "
                    + e.getMessage());
        }
    }

    /**
     * Busca una mascota por su ID.
     */
    @Override
    public Mascota buscarPorId(int id) {

        String sql = "SELECT * FROM mascotas WHERE id = ?";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, id);

            ResultSet resultado = sentencia.executeQuery();

            if (resultado.next()) {

                int duenoId = resultado.getInt("dueno_id");

                Dueno dueno = duenoDAO.buscarPorId(duenoId);

                if (dueno == null) {
                    System.out.println(
                            "No se encontró el dueño de la mascota.");
                    return null;
                }

                try {
                    return new Mascota(
                            resultado.getInt("id"),
                            resultado.getString("nombre"),
                            resultado.getString("especie"),
                            resultado.getString("raza"),
                            resultado.getInt("edad"),
                            dueno
                    );

                } catch (DatosInvalidosException e) {
                    System.out.println(
                            "Los datos de la mascota son inválidos: "
                                    + e.getMessage());
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al buscar la mascota: "
                    + e.getMessage());
        }

        return null;
    }

    /**
     * Actualiza una mascota existente.
     */
    @Override
    public void actualizar(Mascota mascota) {

        String sql = """
                UPDATE mascotas
                SET nombre = ?,
                    especie = ?,
                    raza = ?,
                    edad = ?,
                    dueno_id = ?
                WHERE id = ?
                """;

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setString(1, mascota.getNombre());
            sentencia.setString(2, mascota.getEspecie());
            sentencia.setString(3, mascota.getRaza());
            sentencia.setInt(4, mascota.getEdad());
            sentencia.setInt(5, mascota.getDueno().getId());
            sentencia.setInt(6, mascota.getId());

            sentencia.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Error al actualizar la mascota: "
                    + e.getMessage());
        }
    }

    /**
     * Elimina una mascota por su ID.
     */
    @Override
    public void eliminar(int id) {

        String sql = "DELETE FROM mascotas WHERE id = ?";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, id);

            sentencia.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Error al eliminar la mascota: "
                    + e.getMessage());
        }
    }

    /**
     * Obtiene todas las mascotas registradas.
     */
    @Override
    public List<Mascota> listarTodos() {

        List<Mascota> mascotas = new ArrayList<>();

        String sql = "SELECT * FROM mascotas";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql);
             ResultSet resultado = sentencia.executeQuery()) {

            while (resultado.next()) {

                int duenoId = resultado.getInt("dueno_id");

                Dueno dueno = duenoDAO.buscarPorId(duenoId);

                if (dueno == null) {
                    System.out.println(
                            "No se encontró el dueño de una mascota.");
                    continue;
                }

                try {

                    Mascota mascota = new Mascota(
                            resultado.getInt("id"),
                            resultado.getString("nombre"),
                            resultado.getString("especie"),
                            resultado.getString("raza"),
                            resultado.getInt("edad"),
                            dueno
                    );

                    mascotas.add(mascota);

                } catch (DatosInvalidosException e) {
                    System.out.println(
                            "Se encontró una mascota con datos inválidos: "
                                    + e.getMessage());
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al listar las mascotas: "
                    + e.getMessage());
        }

        return mascotas;
    }
}