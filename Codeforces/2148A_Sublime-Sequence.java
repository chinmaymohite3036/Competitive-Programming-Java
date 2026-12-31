import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;

        int t = sc.nextInt();
        StringBuilder out = new StringBuilder();

        while (t-- > 0) {
            int x = sc.nextInt();
            int n = sc.nextInt();

            if (n % 2 == 0) {
                out.append(0).append('\n');
            } else {
                out.append(x).append('\n');
            }
        }

        System.out.print(out);
        sc.close();
    }
}