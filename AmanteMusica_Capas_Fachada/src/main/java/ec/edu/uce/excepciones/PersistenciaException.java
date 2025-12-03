package ec.edu.uce.excepciones;

public class PersistenciaException extends RuntimeException {
    /**
     * Constructor por omisión. Construye una excepción con un mensaje de error
     * nulo.
     */
    public PersistenciaException() {
    }
    /**
     * Construye una excepción con el mensaje de error del parámetro.
     * @param message Mensaje de error.
     */
    public PersistenciaException(String message) {
        super(message);
    }
    /**
     * Construye una excepción con el mensaje de error del parámetro y la causa
     * original del error.
     * @param msj Mensaje de error.
     * @param causa Causa original del error.
     */
    public PersistenciaException(String msj, Throwable causa) {
        super(msj, causa);
    }
    /**
     * Construye una excepción la causa original del error.
     * @param causa Causa original del error.
     */
    public PersistenciaException(Throwable causa) {
        super(causa);
    }
}
