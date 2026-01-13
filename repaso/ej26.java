import java.util.Scanner;

public class ej26 {

    public static int mayor(int n1, int n2) {
        if (n1 > n2) {
            return n1;
        } else {
            return n2;
        }
    }

    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        System.out.println("Introduce un numero: ");
        int n1 = leer.nextInt();
        System.out.println("Introduce otro numero: ");
        int n2 = leer.nextInt();
        System.out.println("El mayor es " + mayor(n1, n2));
        leer.close();
    }
}
