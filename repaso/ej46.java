public class ej46 {
    public static void main(String[] args) {
        int N = 3;
        int[][] matrizA = { { 1, 2, 3 }, { 1, 2, 3 }, { 1, 2, 3 } };
        int[][] matrizB = { { 1, 2, 3 }, { 1, 2, 3 }, { 1, 2, 3 } };
        int[][] matrizC = new int[N][N];
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                for (int k = 0; k < N; k++) {
                    matrizC[i][j] += matrizA[i][k] * matrizB[k][j];
                }
            }
        }
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                System.out.printf("%5d", matrizC[i][j]);
            }
        }
    }
}
