public class ej45 {
    public static void main(String[] args) {
        int[][] matriz = { { 1, 2, 3 }, { 1, 2, 3, 4, 5 }, { 1, 2 } };
        for (int i = 1; i < matriz.length; i++) {
            System.out.print("Fila " + i + ": ");

            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(matriz[i][j] + " ");
            }
        }
    }
}
