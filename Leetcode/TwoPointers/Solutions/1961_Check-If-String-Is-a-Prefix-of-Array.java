public class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n = s.length();
        int idx = 0;

        for (String word : words) {
            int len = word.length();
            if (idx + len > n) {
                return false;
            }
            for (int i = 0; i < len; i++) {
                if (s.charAt(idx++) != word.charAt(i)) {
                    return false;
                }
            }
            if (idx == n) {
                return true;
            }
        }

        return false;
    }
}