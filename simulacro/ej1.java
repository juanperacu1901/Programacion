package simulacro;

import java.util.Scanner;

public class ej1 {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        int[] mazo = new int[8];
        for (int i = 0; i < mazo.length; i++) {
            System.out.println("Cuanto elixir tiene la  " + (i + 1) + " carta?");
            int n = leer.nextInt();
            while (n <= 0) {
                System.out.println("No existen cartas de 0 o inferior");
                n = leer.nextInt();
            }
            mazo[i] = n;
        }

        int suma = 0;
        for (int j = 0; j < mazo.length; j++) {
            suma = mazo[j] + suma;
        }

        int media = (suma / 8);
        System.out.println("La media es:" + media);
        if (media < 2) {
            System.out.println("El mazo es de ciclado rapido");
        }
        if (media >= 2 && media < 4) {
            System.out.println("El mazo es normal");
        }
        if (media >= 4 && media < 10) {
            System.out.println("El mazo es de beatdown");
        }
        leer.close();
    }
}
