import java.util.Scanner;

public class ej18 {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        System.out.println("Introduce la altura: ");
        int h = leer.nextInt();
        for (int i = 0; i < h; i++) {
            int espacio = h - 1 - i;
            int relleno = (2 * i) + 1;
            System.out.println(" ".repeat(espacio) + "*".repeat(relleno) + " ".repeat(espacio));
        }
        leer.close();
    }
}
