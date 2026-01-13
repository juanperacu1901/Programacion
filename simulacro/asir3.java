package simulacro;

import java.util.Scanner;

public class asir3 {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        System.out.println("Introduce una frase: ");
        String frase = leer.nextLine();

        String[] letra = new String[frase.length()];

        for (int i = 0; i < letra.length; i++) {
            char caracter = frase.charAt(i);
            letra[i] = "" + caracter;
        }

        for (int j = letra.length - 1; j >= 0; j--) {
            System.out.print(letra[j]);
        }
        leer.close();
    }
}
