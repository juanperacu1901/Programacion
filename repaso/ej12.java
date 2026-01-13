import java.util.Scanner;

public class ej12 {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        System.out.println("Introduce un numero: ");
        int num1 = leer.nextInt();
        System.out.println("Introduce otro numero: ");
        int num2 = leer.nextInt();
        int inicio;
        int end;
        if (num1 > num2) {
            inicio = num2;
            end = num1;
        } else {
            inicio = num1;
            end = num2;
        }
        for (int i = inicio; i <= end; i++) {
            if (i % 2 == 0) {
                System.out.println(i + " Es par");
            }
        }
        leer.close();
    }
}
