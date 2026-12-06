import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;

        int t = scanner.nextInt();
        StringBuilder out = new StringBuilder();

        while (t-- > 0) {
            for (int r = 0; r < 8; r++) {
                String row = scanner.next();
                for (int c = 0; c < 8; c++) {
                    char ch = row.charAt(c);
                    if (ch != '.') {
                        out.append(ch);
                    }
                }
            }
            out.append('\n');
        }

        System.out.print(out);
        scanner.close();
    }
}