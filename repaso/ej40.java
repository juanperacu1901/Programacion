public class ej40 {
    public static void main(String[] args) {
        int[] numA = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };
        int[] numB = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };
        int[] numC = new int[numA.length];
        for (int i = 0; i < numA.length; i++) {
            numC[i] = numA[i] + numB[i];
            System.out.print(" " + numC[i]);
        }
    }
}
