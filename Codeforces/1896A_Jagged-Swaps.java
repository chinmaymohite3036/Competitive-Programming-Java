import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;

        int t = scanner.nextInt();
        StringBuilder out = new StringBuilder();

        while (t-- > 0) {
            int n = scanner.nextInt();
            int first = scanner.nextInt();
            for (int i = 1; i < n; i++) {
                scanner.nextInt();
            }

            out.append(first == 1 ? "YES\n" : "NO\n");
        }

        System.out.print(out);
        scanner.close();
    }
}