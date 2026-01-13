import java.util.Scanner;

public class ej29 {

    public static String capicua(int numero) {

        int original = numero;

        int numeroInv = 0;
        int digito;

        while (numero > 0) {
            digito = numero % 10;
            numeroInv = numeroInv * 10 + digito;
            numero = numero / 10;
        }

        if (original == numeroInv) {
            return "Es capicua";
        } else {
            return "No es capicua";
        }
    }

    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        System.out.println("Introduce un numero: ");
        int numero = leer.nextInt();
        leer.close();

        System.out.println(capicua(numero));
    }
}
