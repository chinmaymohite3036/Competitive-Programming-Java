import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;

        int t = scanner.nextInt();
        StringBuilder out = new StringBuilder();

        while (t-- > 0) {
            int n = scanner.nextInt();
            int oddCount = 0;

            for (int i = 0; i < 2 * n; i++) {
                if ((scanner.nextInt() & 1) == 1) {
                    oddCount++;
                }
            }

            out.append(oddCount == n ? "Yes\n" : "No\n");
        }

        System.out.print(out);
        scanner.close();
    }
}