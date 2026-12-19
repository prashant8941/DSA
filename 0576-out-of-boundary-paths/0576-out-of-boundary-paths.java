class Solution {
    public static int mod = 1000000007;

    public static int find(int[][][] dp, int i, int j, int move) {
        int n = dp.length;
        int m = dp[0].length;

        if (i >= n || i < 0 || j >= m || j < 0) {
            return 1;
        }
        if (move == 0) {
            return 0;
        }
        if( dp[i][j][move] != -1 ){
            return dp[i][j][move]; 
        }

        int a = 0;
        int b = 0;
        int c = 0;
        int d = 0;

        a = find(dp, i + 1, j, move - 1);

        b = find(dp, i, j + 1, move - 1);

        c = find(dp, i - 1, j, move - 1);

        d = find(dp, i, j - 1, move - 1);

        return dp[i][j][move] =  (int) (((long) a + b + c + d) % mod);

    }

    public int findPaths(int m, int n, int maxMove, int startRow, int startColumn) {
        int[][][] dp = new int[m][n][maxMove+1];
        for (int i = 0; i <m  ; i++) {
            for (int j = 0; j < n; j++) {
                Arrays.fill(dp[i][j], -1);
            }
        }

        return find(dp, startRow, startColumn, maxMove);

    }
}