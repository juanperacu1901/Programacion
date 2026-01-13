import java.util.Scanner;

public class ej3 {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        System.out.println("Introduce temperatura en celsius: ");
        double temp = leer.nextDouble();
        double fah = (temp * 1.8) + 32;
        System.out.println("La temperatura en Fahrenheit es: " + fah);
        leer.close();
    }
}
