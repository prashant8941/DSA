class Solution {
    public static void swap( int i , int j ,int[]arr){
        int t  = arr[i]; 
        arr[i] = arr[j]; 
        arr[j] = t; 
                
                }
    public void sortColors(int[] nums) {
        int n = nums.length ; 
        int i = 0 ; 
        int j = 0 ; 
        int k = n-1 ; 
        while( j <=  k ){
            if( nums[j] == 1 )j++ ; 
            else if ( nums[j] == 0 ){
                swap(i , j , nums); 
                i++ ; 
                j++ ; 
            }
            else if ( nums[j] == 2){
                swap(j ,  k , nums); 
                k-- ; 
            }
        }
        
    }
}