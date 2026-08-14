package exception;

/**
 * Excepción utilizada cuando no se encuentra
 * un veterinario dentro del sistema.
 */
public class VeterinarioNoEncontradoException extends Exception {

    public VeterinarioNoEncontradoException(String mensaje) {
        super(mensaje);
    }
}
