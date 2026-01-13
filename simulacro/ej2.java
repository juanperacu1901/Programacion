package simulacro;

import java.util.Scanner;

public class ej2 {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        System.out.println("Introduce la altura: ");
        int alt = leer.nextInt();

        int altura_base = alt / 3;
        int altura_cuerpo = alt / 3 + 1;
        int altura_cabeza = alt / 3;

        int anchura;
        if (alt % 2 == 0) {
            anchura = alt / 2;
        } else {
            anchura = (alt / 2) + 1;
        }
        while (altura_cabeza >= 0) {
            System.out.println(" " + " *".repeat(anchura));
            altura_cabeza--;
        }

        int anchura_cuerpo = altura_cuerpo - 1;
        while (altura_cuerpo >= 0) {
            System.out.println("    " + " *".repeat(anchura_cuerpo));
            altura_cuerpo--;
        }
        while (altura_base >= 0) {
            System.out.println(" *".repeat(anchura));
            altura_base--;
        }
        leer.close();
    }
}
