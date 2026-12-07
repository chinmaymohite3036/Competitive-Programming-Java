import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;

        int t = scanner.nextInt();
        StringBuilder out = new StringBuilder();

        while (t-- > 0) {
            int x = scanner.nextInt();
            int minDigit = 9;

            while (x > 0) {
                int d = x % 10;
                if (d < minDigit) {
                    minDigit = d;
                }
                x /= 10;
            }

            out.append(minDigit).append('\n');
        }

        System.out.print(out);
        scanner.close();
    }
}