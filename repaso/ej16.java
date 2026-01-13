import java.util.Scanner;

public class ej16 {
    public static void main(String[] args) {
        int num;
        Scanner leer = new Scanner(System.in);
        System.out.println("Introduce un numero: ");
        num = leer.nextInt();
        for (int i = 1; i < num; i++) {

            if (num % i == 0) {
                System.out.println(i);
            }
        }
        leer.close();
    }
}
