package dao;

import java.util.List;

/**
 * Interfaz genérica para el acceso a datos.
 *
 * @param <T> tipo de objeto que manejará el DAO.
 */
public interface DAO<T> {

    /**
     * Guarda un objeto.
     *
     * @param objeto objeto que se desea guardar.
     */
    void guardar(T objeto);

    /**
     * Busca un objeto mediante su identificador.
     *
     * @param id identificador del objeto.
     * @return objeto encontrado o null si no existe.
     */
    T buscarPorId(int id);

    /**
     * Actualiza un objeto existente.
     *
     * @param objeto objeto que se desea actualizar.
     */
    void actualizar(T objeto);

    /**
     * Elimina un objeto mediante su identificador.
     *
     * @param id identificador del objeto.
     */
    void eliminar(int id);

    /**
     * Obtiene todos los objetos registrados.
     *
     * @return lista de objetos.
     */
    List<T> listarTodos();
}
