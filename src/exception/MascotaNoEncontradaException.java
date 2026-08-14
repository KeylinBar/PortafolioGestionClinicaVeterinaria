package exception;

/**
 * Excepción utilizada cuando no se encuentra
 * una mascota dentro del sistema.
 */
public class MascotaNoEncontradaException extends Exception {

    public MascotaNoEncontradaException(String mensaje) {
        super(mensaje);
    }
}
