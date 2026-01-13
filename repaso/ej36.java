public class ej36 {
    public static void main(String[] args) {
        int[] num = new int[8];
        for (int i = 0; i < num.length; i++) {
            int n = (int) (Math.random() * 100) + 1;
            num[i] = n;
            if (n % 2 == 0) {
                String si = "par";
                System.out.println(n + " " + si);
            } else {
                String no = "impar";
                System.out.println(n + " " + no);
            }
        }
    }
}
