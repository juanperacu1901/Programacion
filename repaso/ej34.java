import java.util.Scanner;

public class ej34 {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        int[] num = new int[10];
        for (int i = 0; i < num.length; i++) {
            System.out.println("Introduce un numero: ");
            int n = leer.nextInt();
            num[i] = n;
        }
        for (int j = 0; j < num.length; j++) {
            System.out.println(num[j]);
        }
        int suma = 0;
        for (int h = 0; h < num.length; h++) {
            suma = suma + num[h];
        }
        int media = (suma / num.length);
        System.out.println("La media es: " + media);
        leer.close();
    }
}
