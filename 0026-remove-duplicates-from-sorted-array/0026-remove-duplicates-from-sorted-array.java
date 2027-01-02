class Solution {
    public static void swap( int i , int j , int[]arr){
        int t = arr[i]; 
        arr[i] = arr[j]; 
        arr[j] =t ; 
    }
    public int removeDuplicates(int[] nums) {
        int n = nums.length ; 
        int i = 0 ; 

     for( int j = 0 ; j < n ;j++){
        if( nums[j]!= nums[i]){
            i++; 
           nums[i] = nums[j];
        }
     }
        return i+1 ; 
        
    }
}