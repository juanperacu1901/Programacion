package simulacro;

import java.util.Scanner;

public class ej3 {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        System.out.println("Introduce una frase: ");
        String frase = leer.nextLine();

        String[] letra = new String[frase.length()];

        for (int i = 0; i < letra.length; i++) {
            char caracter = frase.charAt(i);
            letra[i] = "" + caracter;
        }

        for (int j = 0; j < letra.length; j++) {
            if (letra[j].equals("o") || letra[j].equals("O")) {
                letra[j] = "0";
            }
            System.out.print(letra[j]);
        }
        leer.close();
    }
}