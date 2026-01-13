import java.util.Scanner;

public class ej20 {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        String[] opcion = { "Esta opcion es inutil", "Esta opcion es aun mas inutil",
                "No te lo vas a creer pero esta opcion es inutil", "El sentido de la vida es... se me olvido" };
        System.out.println("-----------MENU------------");
        System.out.println("1-opcion inutil 1");
        System.out.println("2-opcion inutil 2");
        System.out.println("3-opcion inutil 3");
        System.out.println("4-opcion inutil 4");
        System.out.println("5-Salir");
        System.out.println("---------------------------");
        System.out.println("Introduce una opcion: ");
        int opt = leer.nextInt();
        while (opt != 5) {
            System.out.println(opcion[opt - 1]);
            System.out.println("Que quieres hacer ahora:");
            opt = leer.nextInt();
        }
        leer.close();
    }
}
