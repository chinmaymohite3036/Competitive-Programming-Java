import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int a = sc.nextInt();
            int b = sc.nextInt();
            int c = sc.nextInt();
            int d = sc.nextInt();

            if (d < b) {
                System.out.println(-1);
                continue;
            }

            int upMoves = d - b;
            int newX = a + upMoves;

            if (c > newX) {
                System.out.println(-1);
                continue;
            }

            int leftMoves = newX - c;
            System.out.println(upMoves + leftMoves);
        }

        sc.close();
    }
}