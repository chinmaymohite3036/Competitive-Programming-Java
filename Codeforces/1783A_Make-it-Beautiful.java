import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;

        int t = scanner.nextInt();
        int[] a = new int[50];
        StringBuilder out = new StringBuilder();

        while (t-- > 0) {
            int n = scanner.nextInt();
            for (int i = 0; i < n; i++) {
                a[i] = scanner.nextInt();
            }

            if (a[0] == a[n - 1]) {
                out.append("NO\n");
            } else {
                out.append("YES\n");
                out.append(a[n - 1]);
                for (int i = 0; i < n - 1; i++) {
                    out.append(' ').append(a[i]);
                }
                out.append('\n');
            }
        }

        System.out.print(out);
        scanner.close();
    }
}