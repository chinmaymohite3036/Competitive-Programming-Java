import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;

        int n = scanner.nextInt();
        int m = scanner.nextInt();

        int minMoves = (n + 1) / 2;
        int ans = ((minMoves + m - 1) / m) * m;

        System.out.println(ans <= n ? ans : -1);
        scanner.close();
    }
}