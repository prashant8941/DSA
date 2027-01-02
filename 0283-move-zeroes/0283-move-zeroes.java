
class Solution {
    public static void swap(int i , int j , int arr[]){
        int t = arr[i]; 
        arr[i] = arr[j]; 
        arr[j] =t ; 
    }
    public void moveZeroes(int[] nums) {
        int n = nums.length ; 
        int i = 0 ; 
        int j = 0 ; 
        while( j < n ){
            if( nums[j] != 0 ){
                swap( i , j , nums); 
                i++; 
                j++ ; 
            }else{
                j++ ; 
            }
        }
        
    }
}