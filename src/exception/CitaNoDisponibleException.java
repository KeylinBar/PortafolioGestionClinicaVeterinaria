package exception;

/**
 * Excepción utilizada cuando una cita no puede
 * ser registrada debido a un conflicto o condición inválida.
 */
public class CitaNoDisponibleException extends Exception {

    public CitaNoDisponibleException(String mensaje) {
        super(mensaje);
    }
}
