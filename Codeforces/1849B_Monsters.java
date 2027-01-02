import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;

        int t = sc.nextInt();
        StringBuilder out = new StringBuilder();

        while (t-- > 0) {
            int n = sc.nextInt();
            int k = sc.nextInt();

            int[][] monsters = new int[n][2];
            for (int i = 0; i < n; i++) {
                int a = sc.nextInt();
                int rem = a % k;
                if (rem == 0) {
                    rem = k;
                }
                monsters[i][0] = rem;
                monsters[i][1] = i + 1;
            }

            Arrays.sort(monsters, (m1, m2) -> {
                if (m1[0] != m2[0]) {
                    return Integer.compare(m2[0], m1[0]); 
                }
                return Integer.compare(m1[1], m2[1]); 
            });

            for (int i = 0; i < n; i++) {
                out.append(monsters[i][1]);
                if (i < n - 1) out.append(' ');
            }
            out.append('\n');
        }

        System.out.print(out);
        sc.close();
    }
}