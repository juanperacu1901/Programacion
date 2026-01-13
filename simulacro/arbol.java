package simulacro;

import java.util.Scanner;

public class arbol {

    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        System.out.println("Niveles del arbol: ");
        int nivel = leer.nextInt();
        int vacio = nivel - 1, relleno = 0;
        while (vacio >= 0) {
            System.out.println(" ".repeat(vacio) + "*".repeat(relleno) + "*" + "*".repeat(relleno) + " ".repeat(vacio));
            nivel++;
            vacio--;
            relleno++;
        }
        System.out.println(" ".repeat(relleno - 2) + "**" + " ".repeat(relleno));
        leer.close();
    }
}
