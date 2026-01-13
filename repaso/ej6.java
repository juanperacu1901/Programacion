import java.util.Scanner;

public class ej6 {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        System.out.println("Dame un año: ");
        int año = leer.nextInt();
        if (año % 4 == 0 && año % 400 == 0) {
            System.out.println("Es bisiesto");
        } else {
            System.out.println("No es bisiesto");
        }
        leer.close();
    }
}
