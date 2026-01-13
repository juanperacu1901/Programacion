import java.util.Scanner;

public class ej47 {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        System.out.println("En que fila quieres poner la marca?: ");
        int fila = leer.nextInt();
        System.out.println("En que columna quieres poner la marca?: ");
        int columna = leer.nextInt();
        String[][] matriz = new String[8][8];
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz.length; j++) {
                matriz[i][j] = "-";
            }
        }
        matriz[fila][columna] = "*";
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.printf("%8s", matriz[i][j]);
            }
        }
        leer.close();
    }
}
