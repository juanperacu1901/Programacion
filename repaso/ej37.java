import java.util.Scanner;

public class ej37 {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        int[] num = new int[5];
        for (int i = 0; i < num.length; i++) {
            System.out.println("Introduce un numero: ");
            int n = leer.nextInt();
            num[i] = n;
        }
        System.out.println(" ");
        int[] numA = new int[5];
        int i = 4;
        for (int j = 0; j < num.length; j++) {
            if (j == 0) {
                numA[j] = num[num.length - 1];
            } else {
                numA[j] = num[i];
            }
            System.out.println(numA[j]);
            i--;
        }
        leer.close();
    }
}
