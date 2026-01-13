package documentacion;

/**
 * Tenemos una calculadora simple donde insertamos 2 numeros y la accion que
 * queremos hacer
 * hay 4 operaciones simples sumar, restar, multiplicar y dividir
 */

public class calculadora {
    /**
     * Suma
     * El metodo detecta las 2 variables a y b, devolviendo su suma
     * 
     * @param a El numero a.
     * @param b El numero b.
     * @return La suma a + b.
     */

    public int sumar(int a, int b) {
        int sumar = a + b;
        return sumar;
    }

    /**
     * Resta
     * El metodo detecta las 2 variables a y b, devolviendo su resta
     * 
     * @param a El numero a.
     * @param b El numero b.
     * @return La resta a - b.
     */

    public int restar(int a, int b) {
        int restar = a - b;
        return restar;
    }

    /**
     * Multiplicacion
     * El metodo detecta las 2 variables a y b, devolviendo su multiplicacion
     * 
     * @param a El numero a.
     * @param b El numero b.
     * @return La multiplicacion a * b.
     */

    public int mult(int a, int b) {
        int mult = (a * b);
        return mult;
    }

    /**
     * Division
     * El metodo detecta las 2 variables a y b, devolviendo su division
     * 
     * @param a El numero a.
     * @param b El numero b.
     * @return La division a / b.
     */

    public int division(int a, int b) {
        int division = (a / b);
        return division;
    }

    /**
     * Se supone que el metodo main esta completo
     * donde el usuario introduce los numeros a y b
     * Se les muestra el menu de la calculadora
     * y selecciona la operacion requerida
     * saldra mediante la terminal el resultado requerido
     * 
     * @param args
     */
    public static void main(String[] args) {

    }
}
