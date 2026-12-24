import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;

        int t = scanner.nextInt();
        StringBuilder out = new StringBuilder();

        while (t-- > 0) {
            long n = scanner.nextLong();
            long i = 1;
            while (n % i == 0) {
                i++;
            }
            out.append(i - 1).append('\n');
        }

        System.out.print(out);
        scanner.close();
    }
}