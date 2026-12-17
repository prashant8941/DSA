class Solution {
    public static boolean find( int[]arr , int slides[] , int target , int ind  ){
        if( ind  < 0 )return true ; 
        int val = arr[ind]; 
        for( int i = 0 ;i < 4 ; i++){
            if(slides[i]+ val <= target  ){
                slides[i]+=val; 
                if( find( arr , slides , target , ind-1 )){
                    return true ; 
                }
                slides[i]-=val; 

            }
        }
        return false ; 
    }
    public boolean makesquare(int[] matchsticks) {
        int n = matchsticks.length ; 
        int[]slides = new int[4]; 
        int sum = 0 ; 
        for( int ele  : matchsticks ){
            sum+=ele ; 
        }
        if( sum%4!= 0 )return false ; 
        int target = sum/4 ; 
        Arrays.sort(matchsticks); 
        if(matchsticks[n-1] > target  )return false ; 
        return find( matchsticks , slides , target , n-1  ); 
        
    }
}