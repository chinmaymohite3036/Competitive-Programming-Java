import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;

        int t = scanner.nextInt();
        StringBuilder out = new StringBuilder();

        while (t-- > 0) {
            int n = scanner.nextInt();
            String s = scanner.next();

            int x = 0, y = 0;
            boolean passed = false;

            for (int i = 0; i < n; i++) {
                char c = s.charAt(i);
                if (c == 'U') y++;
                else if (c == 'D') y--;
                else if (c == 'R') x++;
                else if (c == 'L') x--;

                if (x == 1 && y == 1) {
                    passed = true;
                    break;
                }
            }

            out.append(passed ? "YES\n" : "NO\n");
        }

        System.out.print(out);
        scanner.close();
    }
}