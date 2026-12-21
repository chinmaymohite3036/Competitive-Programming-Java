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

            int first = s.indexOf('B');
            int last = s.lastIndexOf('B');

            out.append(last - first + 1).append('\n');
        }

        System.out.print(out);
        scanner.close();
    }
}