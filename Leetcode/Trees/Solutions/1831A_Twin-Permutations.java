import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;

        int t = scanner.nextInt();
        StringBuilder out = new StringBuilder();

        while (t-- > 0) {
            int n = scanner.nextInt();
            for (int i = 0; i < n; i++) {
                int a = scanner.nextInt();
                out.append(n + 1 - a);
                if (i + 1 < n) {
                    out.append(' ');
                }
            }
            out.append('\n');
        }

        System.out.print(out);
        scanner.close();
    }
}