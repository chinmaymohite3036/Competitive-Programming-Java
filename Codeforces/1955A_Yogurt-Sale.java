import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;

        int t = scanner.nextInt();
        StringBuilder out = new StringBuilder();

        while (t-- > 0) {
            int n = scanner.nextInt();
            int a = scanner.nextInt();
            int b = scanner.nextInt();

            int pairPrice = Math.min(2 * a, b);
            int totalCost = (n / 2) * pairPrice + (n % 2) * a;

            out.append(totalCost).append('\n');
        }

        System.out.print(out);
        scanner.close();
    }
}