public class OperacionNoValidaException extends Exception { //La excepción forma parte de la clase "Exception" --> Es el padre
    public OperacionNoValidaException(String mensaje) {
        super(mensaje); //Mensaje que viene de la clase principal
    }
}
