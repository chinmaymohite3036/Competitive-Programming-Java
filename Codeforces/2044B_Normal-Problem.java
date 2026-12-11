import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;

        int t = scanner.nextInt();
        StringBuilder out = new StringBuilder();

        while (t-- > 0) {
            String a = scanner.next();
            for (int i = a.length() - 1; i >= 0; i--) {
                char ch = a.charAt(i);
                if (ch == 'p') {
                    out.append('q');
                } else if (ch == 'q') {
                    out.append('p');
                } else {
                    out.append(ch);
                }
            }
            out.append('\n');
        }

        System.out.print(out);
        scanner.close();
    }
}