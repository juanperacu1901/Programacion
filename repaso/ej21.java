import java.util.Scanner;

public class ej21 {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        System.out.println("Introduce un numero: ");
        int num = leer.nextInt();
        for (int i = 1; i < num; i++) {
            int contador = 0;
            if (num % i == 0) {
                contador++;
            }
            if (contador == 2) {
                System.out.println("Es primo");
            } else {
                System.out.println("No es primo");
            }
        }
        leer.close();
    }
}
