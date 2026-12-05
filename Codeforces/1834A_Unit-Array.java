import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;

        int t = scanner.nextInt();
        StringBuilder out = new StringBuilder();

        while (t-- > 0) {
            int n = scanner.nextInt();
            int neg = 0;

            for (int i = 0; i < n; i++) {
                if (scanner.nextInt() == -1) {
                    neg++;
                }
            }

            int pos = n - neg;
            int ops = 0;

            if (neg > pos) {
                int flips = (neg - pos + 1) / 2;
                ops += flips;
                neg -= flips;
            }

            if (neg % 2 != 0) {
                ops++;
            }

            out.append(ops).append('\n');
        }

        System.out.print(out);
        scanner.close();
    }
}