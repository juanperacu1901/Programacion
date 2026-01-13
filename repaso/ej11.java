public static void main(String[] args) {
    Scanner leer = new Scanner(System.in);
    System.out.println("Introduce un numero: ");
    int num = leer.nextInt();
    int suma = 0;
    for (int n = 1; n < num; n++) {
        suma = (n + num);
    }
    System.out.println("La suma total seria: " + suma);
    leer.close();
}
