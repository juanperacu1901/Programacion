import java.util.Scanner;

public class ej4 {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        System.out.println("Introduce un numero: ");
        int num1 = leer.nextInt();
        System.out.println("Introduce el 2º numero: ");
        int num2 = leer.nextInt();
        System.out.println("Introduce el 3º numero: ");
        int num3 = leer.nextInt();
        double media = ((num1 + num2 + num3) / 3);
        System.out.println("Su media es: " + media);
        leer.close();
    }
}
