import java.util.HashSet;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();

        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int[] ans = new int[n];
        HashSet<Integer> seen = new HashSet<>();

        for (int i = n - 1; i >= 0; i--) {
            seen.add(a[i]);
            ans[i] = seen.size();
        }

        StringBuilder out = new StringBuilder();
        for (int i = 0; i < m; i++) {
            int l = sc.nextInt();
            out.append(ans[l - 1]).append('\n');
        }

        System.out.print(out);
        sc.close();
    }
}