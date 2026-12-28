import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] b = new int[n];

        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;

        // Step 1: Read array and find min & max
        for (int i = 0; i < n; i++) {
            b[i] = sc.nextInt();
            if (b[i] < min) min = b[i];
            if (b[i] > max) max = b[i];
        }

        // Step 2: Count how many times min and max appear
        long minCount = 0;
        long maxCount = 0;
        for (int i = 0; i < n; i++) {
            if (b[i] == min) minCount++;
            if (b[i] == max) maxCount++;
        }

        // Step 3: Calculate difference and ways
        int diff = max - min;
        long ways;
        if (min == max) {
            ways = (long) n * (n - 1) / 2;
        } else {
            ways = minCount * maxCount;
        }

        System.out.println(diff + " " + ways);
        sc.close();
    }
}