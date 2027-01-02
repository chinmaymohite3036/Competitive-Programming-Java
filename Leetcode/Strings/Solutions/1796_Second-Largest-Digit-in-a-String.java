class Solution {
    public int secondHighest(String s) {
        int largest = -1;
        int secondLargest = -1;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c >= '0' && c <= '9') {
                int d = c - '0';
                if (d > largest) {
                    secondLargest = largest;
                    largest = d;
                } else if (d > secondLargest && d < largest) {
                    secondLargest = d;
                }
            }
        }

        return secondLargest;
    }
}