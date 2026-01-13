import java.util.Scanner;

public class ej10 {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        String[] mes = { "enero", "febrero", "marzo", "abril", "mayo", "junio", "julio", "agosto", "septiembre",
                "octubre", "noviembre", "diciembre" };
        System.out.println("Introduce el numero del mes: ");
        int num = leer.nextInt();
        while (num > 12 || num < 1) {
            System.out.println("ERROR, introduce un numero (1-12)");
            num = leer.nextInt();
        }
        System.out.println(mes[num]);
        leer.close();
    }
}
