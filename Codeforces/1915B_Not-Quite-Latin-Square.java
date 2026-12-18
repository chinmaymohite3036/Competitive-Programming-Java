import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;

        int t = scanner.nextInt();
        StringBuilder out = new StringBuilder();
        int targetSum = 'A' + 'B' + 'C';

        while (t-- > 0) {
            for (int r = 0; r < 3; r++) {
                String row = scanner.next();
                if (row.indexOf('?') != -1) {
                    int sum = 0;
                    for (int c = 0; c < 3; c++) {
                        char ch = row.charAt(c);
                        if (ch != '?') {
                            sum += ch;
                        }
                    }
                    out.append((char) (targetSum - sum)).append('\n');
                }
            }
        }

        System.out.print(out);
        scanner.close();
    }
}