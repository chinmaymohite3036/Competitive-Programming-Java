import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;

        int t = scanner.nextInt();
        StringBuilder out = new StringBuilder();

        while (t-- > 0) {
            int n = scanner.nextInt();
            int x = scanner.nextInt();

            if (n <= 2) {
                out.append(1).append('\n');
            } else {
                out.append((n - 3) / x + 2).append('\n');
            }
        }

        System.out.print(out);
        scanner.close();
    }
}