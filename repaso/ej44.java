public class ej44 {
    public static void main(String[] args) {
        int[][] matriz = {
                { 10, 20, 30, 40 },
                { 5, 15, 25, 35 },
                { 2, 4, 6, 8 }
        };

        final int NUM_FILAS = matriz.length;
        final int NUM_COLUMNAS = matriz[0].length;

        imprimirMatriz(matriz, NUM_FILAS, NUM_COLUMNAS);
        // fila
        for (int i = 0; i < NUM_FILAS; i++) {
            int sumaFila = 0;
            for (int j = 0; j < NUM_COLUMNAS; j++) {
                sumaFila += matriz[i][j];
            }
            System.out.println("Suma de la Fila " + i + ": " + sumaFila);
        }

        // columnas
        for (int j = 0; j < NUM_COLUMNAS; j++) {
            int sumaColumna = 0;
            for (int i = 0; i < NUM_FILAS; i++) {
                sumaColumna += matriz[i][j];
            }
            System.out.println("Suma de la Columna " + j + " " + sumaColumna);
        }
    }

    public static void imprimirMatriz(int[][] m, int filas, int columnas) {
        System.out.println("--- Matriz 3x4 ---");
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                System.out.print(m[i][j]);
            }
        }
    }
}