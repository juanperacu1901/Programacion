import java.util.Scanner;

public class ej9 {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        System.out.println("Introduce una nota: ");
        int nota = leer.nextInt();
        if (nota < 4) {
            System.out.println("INSUFICIENTE");
        }
        if (nota >= 5 && nota < 6) {
            System.out.println("SUFICIENTE");
        }
        if (nota >= 6 && nota < 7) {
            System.out.println("BIEN");
        }
        if (nota >= 7 && nota < 9) {
            System.out.println("NOTABLE");
        }
        if (nota >= 9 && nota <= 10) {
            System.out.println("SOBRESALIENTE");
        }
        leer.close();
    }
}
