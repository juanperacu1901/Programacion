import java.util.Scanner;

public class ej31 {

    public static int pasarMin(int segundos) {
        int minutos = 0;
        while (segundos >= 60) {
            segundos = (segundos / 60);
            minutos++;
        }
        return minutos;
    }

    public static int pasarHora(int minutos) {
        int horas = 0;
        while (minutos >= 60) {
            minutos = (minutos / 60);
            horas++;
        }
        return horas;
    }

    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        System.out.println("Introduce segundos: ");
        int segundos = leer.nextInt();
        System.out.println(pasarMin(segundos) + " " + pasarHora(segundos) + " " + segundos);
        leer.close();
    }
}
