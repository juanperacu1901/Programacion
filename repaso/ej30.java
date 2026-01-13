import java.util.Scanner;

public class ej30 {

    public static boolean esVocal(String letra) {
        String[] vocal = { "a", "e", "i", "o", "u", "A", "E", "I", "O", "U" };
        if (letra.length() != 1) {
            return false;
        }

        for (int i = 0; i < vocal.length; i++) {
            if (letra.equals(vocal[i])) {
                return true;
            }
        }

        return false;
    }

    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

        System.out.println("Introduce una vocal: ");
        String letra = leer.nextLine();
        if (esVocal(letra)) {
            System.out.println("Si es una vocal");
        } else {
            System.out.println("No es una vocal");
        }

        leer.close();
    }
}