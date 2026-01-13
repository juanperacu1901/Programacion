import java.util.Scanner;

public class ej7 {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        System.out.println("Introduce un numero: ");
        int num = leer.nextInt();
        if (num % 3 == 0) {
            System.out.println("Es multiplo de 3");
        } else {
            System.out.println("No es multiplo de 3");
        }
        if (num % 5 == 0) {
            System.out.println("Es multiplo de 5");
        } else {
            System.out.println("No es multiplo de 5");
        }
        leer.close();
    }
}
