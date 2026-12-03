import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;

        int t = scanner.nextInt();
        StringBuilder out = new StringBuilder();

        while (t-- > 0) {
            int a = scanner.nextInt();
            int b = scanner.nextInt();
            int c = scanner.nextInt();
            int n = scanner.nextInt();

            int max = Math.max(a, Math.max(b, c));
            int needed = (max - a) + (max - b) + (max - c);

            if (n >= needed && (n - needed) % 3 == 0) {
                out.append("YES\n");
            } else {
                out.append("NO\n");
            }
        }

        System.out.print(out);
        scanner.close();
    }
}