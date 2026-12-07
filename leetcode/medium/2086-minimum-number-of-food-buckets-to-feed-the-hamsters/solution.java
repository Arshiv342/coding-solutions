class Solution {
    public int minimumBuckets(String hamsters) {

        int n = hamsters.length();
        int ans = 0;

        for (int i = 0; i < n; i++) {

            if (hamsters.charAt(i) != 'H') {
                continue;
            }

            // Prefer placing bucket on right
            if (i + 1 < n && hamsters.charAt(i + 1) == '.') {
                ans++;
                i += 2;
            }

            // Otherwise place bucket on left
            else if (i > 0 && hamsters.charAt(i - 1) == '.') {
                ans++;
            }

            // Impossible to feed
            else {
                return -1;
            }
        }

        return ans;
    }
}