import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;

        int n = scanner.nextInt();
        String s = scanner.next();

        int[] freq = new int[26 * 26];
        int maxCount = 0;
        char bestFirst = s.charAt(0);
        char bestSecond = s.charAt(1);

        for (int i = 0; i < n - 1; i++) {
            char c1 = s.charAt(i);
            char c2 = s.charAt(i + 1);
            int idx = (c1 - 'A') * 26 + (c2 - 'A');
            int count = ++freq[idx];

            if (count > maxCount) {
                maxCount = count;
                bestFirst = c1;
                bestSecond = c2;
            }
        }

        System.out.println("" + bestFirst + bestSecond);
        scanner.close();
    }
}