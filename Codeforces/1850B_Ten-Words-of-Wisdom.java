import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;

        int t = scanner.nextInt();
        StringBuilder out = new StringBuilder();

        while (t-- > 0) {
            int n = scanner.nextInt();
            int maxQuality = -1;
            int winner = -1;

            for (int i = 1; i <= n; i++) {
                int a = scanner.nextInt();
                int b = scanner.nextInt();

                if (a <= 10 && b > maxQuality) {
                    maxQuality = b;
                    winner = i;
                }
            }

            out.append(winner).append('\n');
        }

        System.out.print(out);
        scanner.close();
    }
}