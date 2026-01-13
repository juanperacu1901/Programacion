import java.util.Scanner;

public class ej27 {

    public static int areaTriangulo(int base, int alt) {
        int area = (base * alt) / 2;
        return area;
    }

    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        System.out.println("Intoduce la base del triangulo: ");
        int base = leer.nextInt();
        System.out.println("Introduce la altura: ");
        int alt = leer.nextInt();
        System.out.println("El area del triangulo es: " + areaTriangulo(base, alt));
        leer.close();
    }
}
