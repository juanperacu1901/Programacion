import java.util.Scanner;

public class ej35 {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        int[] num = new int[8];
        for (int i = 0; i < num.length; i++) {
            System.out.println("Introduce un numero: ");
            int n = leer.nextInt();
            num[i] = n;
        }
        int max = num[0];
        for (int j = 1; j < num.length; j++) {
            max = Math.max(max, num[j]);
        }
        System.out.println("el maximo es: " + max);
        leer.close();
    }
}
