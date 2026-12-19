class Solution {
    public int maxTurbulenceSize(int[] arr) {
        int n = arr.length ; 
        int[]dp = new int[n+1]; 

        // odd   > 
        // even  < 
        int max = 0 ; 
        for( int i = 1 ;i <n ;i ++){
            if( (i-1)%2 != 0 && arr[i-1] > arr[i] ){
                dp[i] = 1+ dp[i-1] ; 
                max = Math.max( max , dp[i]); 

            }else if( (i-1)%2 == 0 && arr[i-1] < arr[i]){
                dp[i] = 1+ dp[i-1]; 
                max = Math.max( max , dp[i]); 

            }
        }
        Arrays.fill(dp  , 0 ); 
       
        for( int i = 1 ;i <n ;i ++){
            if( (i-1)%2 == 0 && arr[i-1] > arr[i] ){
                dp[i] = 1+ dp[i-1] ; 
                max = Math.max( max , dp[i]); 

            }else if( (i-1)%2 != 0 && arr[i-1] < arr[i]){
                dp[i] = 1+ dp[i-1]; 
                max = Math.max( max , dp[i]); 

            }
        }
       
        return max+1 ; 
    }
}