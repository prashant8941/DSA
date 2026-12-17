class Solution {
    public static int find( int count ){
        int sum = 0 ; 
        for( int i = count  ; i>= 0 ; i--){
            sum+= i ; 
        }
        return sum ; 
    }
    public int numberOfArithmeticSlices(int[] nums) {
        int n = nums.length ; 
        if( n<= 2 )return 0 ; 
        int[]dp = new int[n]; 
        boolean[]arith = new boolean[n]; 
        Arrays.fill( arith , false ); 
        int count =  1 ; 
        for( int i = 2 ; i  < n ;i++){
            int b = nums[i] - nums[i-1]; 
            int sb = nums[i-1] - nums[i-2]; 
            if( b == sb ){
                if( arith[i-1]){
                    count++ ; 
                    dp[i] =  find(count); 
                }else{
                    count  =1 ; 
                    dp[i]  = dp[i-1]+1 ; 
                }
                arith[i] = true ; 
               
            }else{
                dp[i]= dp[i-1]; 
            }
        }
        return dp[n-1] ; 
        
    }
}