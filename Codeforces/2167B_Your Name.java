import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;

        int q = scanner.nextInt();
        int[] freq = new int[26];
        StringBuilder out = new StringBuilder();

        while (q-- > 0) {
            int n = scanner.nextInt();
            String s = scanner.next();
            String t = scanner.next();

            for (int i = 0; i < n; i++) {
                freq[s.charAt(i) - 'a']++;
                freq[t.charAt(i) - 'a']--;
            }

            boolean match = true;
            for (int i = 0; i < 26; i++) {
                if (freq[i] != 0) {
                    match = false;
                    freq[i] = 0; 
                }
            }

            out.append(match ? "YES\n" : "NO\n");
        }

        System.out.print(out);
        scanner.close();
    }
}