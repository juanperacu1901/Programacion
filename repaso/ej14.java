import java.util.Scanner;

public class ej14 {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        System.out.println("Introduce un numero: ");
        int num = leer.nextInt();
        int contador = 0;
        int suma = 0;
        while (contador != 2) {
            suma = suma + num;
            System.out.println("Introduce otro numero: ");
            num = leer.nextInt();
            if (num == 0) {
                contador++;
            } else {
                if (contador == 1) {
                    contador--;
                }
            }
        }
        System.out.println(suma);
        leer.close();
    }
}
