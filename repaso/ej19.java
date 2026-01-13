import java.util.Scanner;

public class ej19 {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        System.out.println("Introduce un numero");
        int num = leer.nextInt();
        int random = (int) Math.random() * 101;
        System.out.println(random);
        while (num != random) {
            if (num > random) {
                System.out.println("El numero es mayor");
            } else {
                System.out.println("El numero es menor");
            }
            System.out.println("Introduce otro numero: ");
            num = leer.nextInt();
        }
        leer.close();
    }
}
