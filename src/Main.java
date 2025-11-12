//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Calculadora calculadora = new Calculadora();
        try {
            System.out.println("Resultado: " + calculadora.calcular(10,5.8,"suma"));
            System.out.println("Resultado: " + calculadora.calcular(10,3,"division"));
            System.out.println("Resultado: " + calculadora.calcular(10,0,"hola")); //Lanzará una excepción --> Si lanza un error ya no sigue con el siguiente

        } catch (OperacionNoValidaException e) { //Error de operación
            System.out.println("Error: " + e.getMessage());
        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage()); //Error división
        }
    }
}