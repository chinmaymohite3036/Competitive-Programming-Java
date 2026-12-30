import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;

        int t = sc.nextInt();
        StringBuilder out = new StringBuilder();

        while (t-- > 0) {
            int n = sc.nextInt();
            int ans = sc.nextInt();
            for (int i = 1; i < n; i++) {
                ans &= sc.nextInt();
            }
            out.append(ans).append('\n');
        }
        System.out.print(out);
    }
}