package exception;

/**
 * Excepción utilizada cuando se ingresan datos inválidos
 * dentro del sistema de la clínica veterinaria.
 */
public class DatosInvalidosException extends Exception {

    public DatosInvalidosException(String mensaje) {
        super(mensaje);
    }
}