public class ej43 {
    public static void main(String[] args) {
        int[][] num = new int[5][5];

        for (int i = 0; i < num.length; i++) {
            for (int j = 0; j < num[i].length; j++) {
                int n = (int) (Math.random() * 100) + 1;
                num[i][j] = n;
            }
        }
        System.out.println();
        for (int i = 0; i < num.length; i++) {
            for (int j = 0; j < num[i].length; j++) {
                System.out.println(num[i][j]);
            }
        }
        int max = num[0][0];
        for (int i = 0; i < num.length; i++) {
            for (int j = 0; j < num[i].length; j++) {
                max = Math.max(max, num[i][j]);
                System.out.println(max);
            }
        }
        System.out.println();
    }
}
