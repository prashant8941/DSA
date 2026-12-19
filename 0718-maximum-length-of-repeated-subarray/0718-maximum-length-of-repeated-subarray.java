class Solution {
    public int findLength(int[] nums1, int[] nums2) {
        int n = nums1.length ; 
        int m = nums2.length ; 
        int max = 0 ; 
        boolean cond = false ; 
        int[][]dp = new int[n][m]; 
        for( int i = 0 ;i < n ;i++){
            if( nums2[0] == nums1[i]){
                cond = true ; 
                dp[i][0] = 1 ; 
            }
        }
        for( int j = 0 ;j < m ;j++){
            if( nums1[0] == nums2[j]){
                cond = true ; 
                dp[0][j] = 1; 
            }
        }
        if( cond ){
            max = 1 ; 
        }

        for(int i = 1 ;i <n ;i++ ){
            for( int j = 1 ;j < m ;j++){
                if( nums1[i] == nums2[j]){
                    dp[i][j] =1 + dp[i-1][j-1]; 
                    max = Math.max( max , dp[i][j]); 
                }else{
                    dp[i][j] = 0 ; 
                }
            }
        }
        return max ;  
        
    }
}