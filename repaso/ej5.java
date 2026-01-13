import java.util.Scanner;

public class ej5 {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        System.out.println("Introduce un numero: ");
        int num = leer.nextInt();
        if (num % 2 == 0) {
            System.out.println("Es par");
        } else {
            System.out.println("No es par");
        }
        leer.close();
    }
}
