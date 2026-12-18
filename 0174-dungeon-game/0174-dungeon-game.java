class Solution {
    public int calculateMinimumHP(int[][] dungeon) {
        int n = dungeon.length ; 
        int m = dungeon[0].length ; 
        int[][]dp = new int[n+1][m+1]; 
        for( int i = 0 ;i <= n ;i++){
            Arrays.fill(dp[i] , (int)1e9); 
        }
        dp[n-1][m] = 1 ; 
        dp[n][m-1] = 1 ; 
        for( int i = n-1 ; i>= 0 ;i --){
            for( int j = m-1 ;j >= 0 ; j--){
                int need = Math.min( dp[i][j+1] , dp[i+1][j]); 
                dp[i][j] = Math.max( 1 , need - dungeon[i][j]); 
            }
        }
        return dp[0][0]; 

        
    }
}