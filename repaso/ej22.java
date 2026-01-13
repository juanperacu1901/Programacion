import java.util.Scanner;

public class ej22 {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        System.out.println("Hasta que numero quieres la secuencia? :");
        int n = leer.nextInt();
        int primer = 0;
        int segun = 1;
        for (int i = 0; i <= n; i++) {
            if (i == 0) {
                System.out.println(primer);
            }
            System.out.println(segun);
            int suma = primer + segun;
            primer = segun;
            segun = suma;
        }
        leer.close();
    }
}
