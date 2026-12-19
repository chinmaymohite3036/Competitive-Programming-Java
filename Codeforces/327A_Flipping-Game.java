import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;

        int n = scanner.nextInt();
        int ones = 0;
        int curGain = 0;
        int maxGain = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            int x = scanner.nextInt();
            int diff;
            if (x == 1) {
                ones++;
                diff = -1;
            } else {
                diff = 1;
            }

            curGain = Math.max(diff, curGain + diff);
            if (curGain > maxGain) {
                maxGain = curGain;
            }
        }

        System.out.println(ones + maxGain);
        scanner.close();
    }
}