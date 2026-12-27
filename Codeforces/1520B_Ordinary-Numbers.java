import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;

        int t = sc.nextInt();
        StringBuilder out = new StringBuilder();

        while (t-- > 0) {
            int n = sc.nextInt();
            int count = 0;

            for (int d = 1; d <= 9; d++) {
                long num = d;
                while (num <= n) {
                    count++;
                    num = num * 10 + d;
                }
            }

            out.append(count).append('\n');
        }

        System.out.print(out);
        sc.close();
    }
}