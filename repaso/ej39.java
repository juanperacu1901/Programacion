import java.util.Scanner;

public class ej39 {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        String[] nombres = { "Juan", "Pepe", "Marcos", "Leonardo", "Maripili" };
        System.out.println("Introduce un nombre: ");
        String name = leer.nextLine();
        for (int i = 0; i < nombres.length; i++) {
            if (name.equals(nombres[i])) {
                System.out.println("NOMBRE ENCONTRADO");
            }
        }
        leer.close();
    }
}
