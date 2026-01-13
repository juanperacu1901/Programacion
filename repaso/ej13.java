import java.util.Scanner;

public class ej13 {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        System.out.println("Introduce la contraseña: ");
        String intento = leer.nextLine();
        String contraseña = "DAM2025";
        while (!intento.equals(contraseña)) {
            System.out.println("ERROR introduce la contraseña correcta: ");
            intento = leer.nextLine();
        }
        leer.close();
    }
}
