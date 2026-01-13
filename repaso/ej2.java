import java.util.Scanner;

public class ej2 {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        System.out.println("Introduzca la base: ");
        int base = leer.nextInt();
        System.out.println("Introduzca la altura");
        int alt = leer.nextInt();
        System.out.println("La altura es:" + (base * alt));
        leer.close();
    }
}
