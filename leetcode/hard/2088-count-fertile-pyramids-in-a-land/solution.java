
class Solution {

    public int countPyramids(int[][] grid) {

        int m = grid.length;
        int n = grid[0].length;

        return count(grid, m, n, true)
             + count(grid, m, n, false);
    }

    private int count(int[][] grid, int m, int n, boolean normal) {

        int[][] dp = new int[m][n];
        int ans = 0;

        // Normal: bottom to top
        // Inverse: top to bottom
        int start = normal ? m - 1 : 0;
        int end = normal ? -1 : m;
        int step = normal ? -1 : 1;

        for (int i = start; i != end; i += step) {

            for (int j = 0; j < n; j++) {

                if (grid[i][j] == 0) {
                    continue;
                }

                dp[i][j] = 1;

                // Correct dependency direction
                int nextRow = normal ? i + 1 : i - 1;

                if (nextRow < 0 || nextRow >= m) {
                    continue;
                }

                if (j > 0 && j < n - 1) {

                    dp[i][j] = 1 + Math.min(
                        dp[nextRow][j - 1],
                        Math.min(
                            dp[nextRow][j],
                            dp[nextRow][j + 1]
                        )
                    );
                }

                ans += dp[i][j] - 1;
            }
        }

        return ans;
    }
}
