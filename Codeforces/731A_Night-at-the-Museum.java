import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNext()) return;

        String s = scanner.next();
        int rotations = 0;
        int curr = 'a';

        for (int i = 0, n = s.length(); i < n; i++) {
            int next = s.charAt(i);
            int diff = Math.abs(next - curr);
            rotations += Math.min(diff, 26 - diff);
            curr = next;
        }

        System.out.println(rotations);
        scanner.close();
    }
}