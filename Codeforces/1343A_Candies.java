import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;

        int t = scanner.nextInt();
        StringBuilder out = new StringBuilder();

        while (t-- > 0) {
            int n = scanner.nextInt();
            for (int k = 2; k < 30; k++) {
                int denom = (1 << k) - 1;
                if (n % denom == 0) {
                    out.append(n / denom).append('\n');
                    break;
                }
            }
        }

        System.out.print(out);
        scanner.close();
    }
}