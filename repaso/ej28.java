import java.util.Scanner;

public class ej28 {

    public static int MCD(int n1, int n2) {
        if (n1 == 0 || n2 == 0) {
            return 0;
        }
        int menor = Math.min(n1, n2);
        int mcd = 1;
        for (int i = menor; i >= 1; i--) {
            if (n1 % i == 0 && n2 % i == 0) {
                mcd = i;
                break;
            }
        }
        return mcd;
    }

    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

        System.out.println("Introduce un numero: ");
        int n1 = leer.nextInt();

        System.out.println("Introduce otro numero: ");
        int n2 = leer.nextInt();

        System.out.println("El mcd es: " + MCD(n1, n2));

        leer.close();
    }
}