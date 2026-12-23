import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;

        int t = scanner.nextInt();
        StringBuilder out = new StringBuilder();

        while (t-- > 0) {
            int l = scanner.nextInt();
            int r = scanner.nextInt();

            if (2 * l <= r) {
                out.append(l).append(' ').append(2 * l).append('\n');
            } else {
                out.append("-1 -1\n");
            }
        }

        System.out.print(out);
        scanner.close();
    }
}