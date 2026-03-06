public class pruebaCalculadora {

    public static void main(String[] args) {

        Calculadora calc = new Calculadora(10, 3);

        System.out.println("=== Prueba de Calculadora ===");
        System.out.println("Números: 10 y 3");
        System.out.println();

        System.out.println("Suma:          " + calc.realizarOperacion("suma"));
        System.out.println("Resta:         " + calc.realizarOperacion("resta"));
        System.out.println("Multiplicar:   " + calc.realizarOperacion("multiplicar"));
        System.out.println("Dividir:       " + calc.realizarOperacion("dividir"));
        System.out.println("Módulo:        " + calc.realizarOperacion("modulo"));

        // Prueba módulo entre cero
        System.out.println();
        System.out.println("--- Prueba módulo entre cero ---");
        Calculadora calcCero = new Calculadora(10, 0);
        System.out.println("Módulo por 0:  " + calcCero.realizarOperacion("modulo"));
    }
}