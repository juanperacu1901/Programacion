package simulacro;

import java.util.Scanner;

public class asir2 {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        System.out.println("Introduce la altura de cada cuadrado (son 4)");
        int alt = leer.nextInt();
        int vacio = ((alt * 2) - 2);
        for (int i = 0; i < alt - 1; i++) {
            if (i == 0) {
                System.out.println("* ".repeat((alt * 2) + 1));
            }
            if (i < ((alt * 2) - 1)) {
                System.out.println("* " + " ".repeat(vacio - 1) + "* " + " " + "* " + " ".repeat(vacio - 1) + "* ");
            }
            if (i == ((alt) - 2)) {
                System.out.println("* ".repeat((alt * 2) + 1));
            }
        }
        for (int j = 0; j < alt - 1; j++) {
            if (j == 0) {
                System.out.println("* ".repeat((alt * 2) + 1));
            }
            if (j < ((alt * 2) - 1)) {
                System.out.println("* " + " ".repeat(vacio - 1) + "* " + " " + "* " + " ".repeat(vacio - 1) + "* ");
            }
            if (j == ((alt) - 2)) {
                System.out.println("* ".repeat((alt * 2) + 1));
            }
        }
        leer.close();
    }
}
