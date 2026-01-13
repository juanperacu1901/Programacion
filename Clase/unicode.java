public class unicode {
    public static void main(String[] args) {
        String texto[] = { "p", "r", "o", "g", "r", "a", "m", "a", "c", "i", "o", "n", "e", "n", "j", "a", "v", "a" };
        String unicode[] = { "║", "╔", "╗", "╚", "╝", "═", "╦", "╩" };
        for (int i = 0; i <= 4; i++) {
            if (i == 0) {
                System.out.println(unicode[1] + unicode[5].repeat(41) + unicode[2]);
                System.out.println(unicode[0] + " ".repeat(41) + unicode[0]);
            }
            if (i == 2) {
                System.out.println(
                        unicode[0] + " ".repeat(3) + texto[0] + " " + texto[1] + " " + texto[2] + " " + texto[3] + " "
                                + texto[4] + " " + texto[5] + " "
                                + texto[6] + " " + texto[7] + " " + texto[8] + " " + texto[9] + " " + texto[10] + " "
                                + texto[11] + " " + texto[12] + " " + texto[13] + " "
                                + texto[14] + " " + texto[15] + " " + texto[16] + " " + texto[17] + " ".repeat(3)
                                + unicode[0]);
            }
            if (i == 3) {
                System.out.println(unicode[0] + " ".repeat(41) + unicode[0]);
            }
            if (i == 4) {
                System.out.println(unicode[3] + unicode[5].repeat(41) + unicode[4]);
            }
        }
    }
}