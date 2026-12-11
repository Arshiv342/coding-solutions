
import java.util.*;

class Solution {
    public boolean canMakeSubsequence(String s, String t) {

        int n = s.length();
        int m = t.length();

        if (n > m) return false;

        int[] left = new int[n];
        int[] right = new int[n];

        Arrays.fill(left, -1);
        Arrays.fill(right, -1);

        // Prefix: Match s from left to right
        int j = 0;

        for (int i = 0; i < n; i++) {

            while (j < m && s.charAt(i) != t.charAt(j)) {
                j++;
            }

            if (j == m) break;

            left[i] = j;
            j++;
        }

        // Suffix: Match s from right to left
        j = m - 1;

        for (int i = n - 1; i >= 0; i--) {

            while (j >= 0 && s.charAt(i) != t.charAt(j)) {
                j--;
            }

            if (j < 0) break;

            right[i] = j;
            j--;
        }

        // Try replacing each character of s
        for (int i = 0; i < n; i++) {

            boolean prefixOK = (i == 0 || left[i - 1] != -1);
            boolean suffixOK = (i == n - 1 || right[i + 1] != -1);

            int l = (i == 0) ? -1 : left[i - 1];
            int r = (i == n - 1) ? m : right[i + 1];

            if (prefixOK && suffixOK && l + 1 < r) {
                return true;
            }
        }

        return false;
    }
}
