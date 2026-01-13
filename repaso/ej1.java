import java.util.Scanner;

public class ej1 {

    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        String comida = "Rabo de toro";
        double precio = 11.50;
        boolean esSaludable = false;
        System.out.println(comida + " vale " + precio + esSaludable);
        leer.close();
    }
}
