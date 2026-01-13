import java.util.Scanner;

public class ej25 {

    public static int contar(int num) {
        if (num == 0) {
            return 1;
        }
        int contador = 0;
        while (num > 0) {
            num = num / 10;
            contador++;
        }
        return contador;
    }

    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        System.out.println("Introduce un numero: ");
        int num = leer.nextInt();
        contar(num);
        leer.close();
    }
}
