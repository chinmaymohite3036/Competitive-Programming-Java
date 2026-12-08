import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;

        int t = scanner.nextInt();
        StringBuilder out = new StringBuilder();

        while (t-- > 0) {
            int n = scanner.nextInt();
            int count = 0;

            while (n >= 10) {
                count += 9;
                n /= 10;
            }
            count += n;

            out.append(count).append('\n');
        }

        System.out.print(out);
        scanner.close();
    }
}