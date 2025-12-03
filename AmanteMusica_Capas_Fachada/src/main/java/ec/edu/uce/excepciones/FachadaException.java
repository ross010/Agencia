package ec.edu.uce.excepciones;

public class FachadaException extends RuntimeException {

    /**
     * Construye una excepción con un mensaje de error nulo.
     */
    public FachadaException(){
    }
    /**
     * Construye una excepción con el mensaje de error del parámetro.
     * @param message Mensaje de error.
     */
    public FachadaException(String message) {
        super(message);
    }
    /**
     * Construye una excepción con el mensaje de error del parámetro y la causa
     * original del error.
     * @param msj Mensaje de error.
     * @param causa Causa original del error.
     */
    public  FachadaException(String msj, Throwable causa) {
        super(msj, causa);
    }
    /**
     * Construye una excepción la causa original del error.
     * @param causa Causa original del error.
     */
    public FachadaException(Throwable causa) {
        super(causa);
    }
}
