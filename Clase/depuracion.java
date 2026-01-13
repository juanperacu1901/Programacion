public class depuracion {
    public static void main(String[] args) {
        int[] datos = { 2, 4, 6, 8 };
        int resultado = procesar(datos);
        System.out.println("Resultado final: " + resultado);
    }

    public static int procesar(int[] valores) {
        return duplicar(sumar(valores));
    }

    public static int sumar(int[] numeros) {
        int total = 0;
        for (int i = 0; i <= numeros.length; i++) {
            total += numeros[i];
        }
        return total;
    }

    public static int duplicar(int x) {
        return x * 2;
    }
}
