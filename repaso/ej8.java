import java.util.Scanner;

public class ej8 {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        System.out.println("Introduce tu sueldo: ");
        double sueldo = leer.nextDouble();
        System.out.println("El sueldo con IVA es " + (sueldo * 0.21) + " y con IRPF es " + (sueldo * 0.15));
        System.out.println("En total es: " + ((sueldo * 0.15) * 0.21));
        leer.close();
    }
}
