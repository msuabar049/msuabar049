public class pruebaCalculadora {

    /*
     * This is the main method of the program.
     * 
     * @param numero1 The first number of the operation.
     * 
     * @param numero2 The second number of the operation.
     * 
     * @param operacion The operation to be performed.
     * 
     * @return The result of the operation.
     * 
     * @see Calculadora
     * 
     * @msuabar049
     */

    public static void main(String[] args) {
        // suma
        Calculadora calculadora = new Calculadora(2, 3, "+");
        calculadora.realizarOperacion();
        System.out.println("Suma: " + calculadora.getResultado());

        // resta
        Calculadora calculadora2 = new Calculadora(2, 3, "-");
        calculadora2.realizarOperacion();
        System.out.println("Suma: " + calculadora2.getResultado());

        // Multiplicación
        Calculadora calculadora3 = new Calculadora(2, 3, "*");
        calculadora3.realizarOperacion();
        System.out.println("Multiplicación: " + calculadora3.getResultado());

        // division
        Calculadora calculadora4 = new Calculadora(2, 3, "/");
        calculadora4.realizarOperacion();
        System.out.println("Division: " + calculadora4.getResultado());

        // modulo
        Calculadora calculadora5 = new Calculadora(10, 5, "%");
        calculadora5.realizarOperacion();
        System.out.println("Módulo: " + calculadora5.getResultado());

    }

}
