import java.util.Scanner;

public class ej38 {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        int[] num = new int[8];
        for (int i = 0; i < num.length; i++) {
            int n = (int) (Math.random() * 15) + 1;
            num[i] = n;
        }
        System.out.println("Introduce un numero: ");
        int numero = leer.nextInt();
        for (int j = 0; j < num.length; j++) {
            if (numero == num[j]) {
                System.out.println("Existe en la posicion: " + j);
                break;
            } else {
                System.out.println("No existe vuelve a intentarlo");
                numero = leer.nextInt();
            }
        }
        leer.close();
    }
}
