import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;

        int t = scanner.nextInt();
        StringBuilder out = new StringBuilder();

        while (t-- > 0) {
            int n = scanner.nextInt();
            int k = scanner.nextInt();
            int q = scanner.nextInt();

            long ways = 0;
            int streak = 0;

            for (int i = 0; i < n; i++) {
                int temp = scanner.nextInt();
                if (temp <= q) {
                    streak++;
                    if (streak >= k) {
                        ways += (streak - k + 1);
                    }
                } else {
                    streak = 0;
                }
            }

            out.append(ways).append('\n');
        }

        System.out.print(out);
        scanner.close();
    }
}