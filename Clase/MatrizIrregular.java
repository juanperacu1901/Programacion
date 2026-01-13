import java.util.Scanner;

public class MatrizIrregular {

    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        String unicode[] = { "║", "╔", "╗", "╚", "╝", "═", "╦", "╩" };

        System.out.print("Introduce el tamaño del array: ");
        int tamaño = leer.nextInt();
        int[] Array = new int[tamaño];

        int Ndig = 0;

        for (int i = 0; i < Array.length; i++) {
            System.out.print("Valor para la posición " + i + ": ");
            Array[i] = leer.nextInt();

            int lenActual = String.valueOf(i).length();
            if (lenActual > Ndig) {
                Ndig = lenActual;
            }
        }

        leer.close();

        int anchoCelda = Ndig + 2;

        System.out.print(unicode[1]); // ╔
        for (int i = 0; i < Array.length; i++) {
            System.out.print(unicode[5].repeat(anchoCelda));
            if (i < Array.length - 1) {
                System.out.print(unicode[6]);
            }
        }
        System.out.println(unicode[2]);

        for (int j = 0; j < Array.length; j++) {
            System.out.print(unicode[0]);
            String formato = "%" + anchoCelda + "d";
            System.out.print(String.format(formato, Array[j]));
        }
        System.out.println(unicode[0]);

        System.out.print(unicode[3]);
        for (int i = 0; i < Array.length; i++) {
            System.out.print(unicode[5].repeat(anchoCelda));
            if (i < Array.length - 1) {
                System.out.print(unicode[7]);
            }
        }
        System.out.println(unicode[4]);
    }
}
