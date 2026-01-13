import java.util.Scanner;

public class ej24 {

    public static String esNegativo(int num) {

        if (num < 0) {
            return "Es negativo";
        } else {
            return "Es positivo";
        }
    }

    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        System.out.println("Introduce un numero: ");
        int num = leer.nextInt();

        String resultado = esNegativo(num);
        System.out.println(resultado);

        leer.close();
    }
}