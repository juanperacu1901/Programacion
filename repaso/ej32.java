import java.util.Scanner;

public class ej32 {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        System.out.println("Introduce un numero: ");
        double num = leer.nextDouble();
        num = num * 100;
        num = num * 0.01;
        System.out.println(num);
        leer.close();
    }
}
