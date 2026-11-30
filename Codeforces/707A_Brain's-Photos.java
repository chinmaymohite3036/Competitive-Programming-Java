import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;

        int n = scanner.nextInt();
        int m = scanner.nextInt();
        int totalPixels = n * m;

        for (int i = 0; i < totalPixels; i++) {
            char c = scanner.next().charAt(0);
            if (c == 'C' || c == 'M' || c == 'Y') {
                System.out.println("#Color");
                scanner.close();
                return;
            }
        }

        System.out.println("#Black&White");
        scanner.close();
    }
}