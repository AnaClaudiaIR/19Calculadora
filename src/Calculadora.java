public class Calculadora {
    public double calcular(double num1, double num2, String operacion) throws OperacionNoValidaException{
        switch(operacion){
            case "suma":
                return num1 + num2;
            case "resta":
                return num1 - num2;
            case "multiplicacion":
                return num1 * num2;
            case "division":
                if(num2 == 0){
                    throw new ArithmeticException("No se puede dividir entre 0."); //Lanza la excepción de la división entre 0.
                }
                return num1 / num2;
            default:
                throw new OperacionNoValidaException("Operación no válida: " + operacion); //Excepción "personalizada" --> Operación no válida
        }
    }
}
