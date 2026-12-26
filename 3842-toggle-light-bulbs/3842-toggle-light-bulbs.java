class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
   List<Integer>ans = new ArrayList<>(); 
   int []arr = new int[101]; 
   for( Integer ele : bulbs){
    if( arr[ele] == 1){
        arr[ele] = 0 ; 
    }else{
        arr[ele] = 1 ; 
    }
   }
   for( int i = 0 ;i < arr.length  ; i++){
    if( arr[i] == 1 ){
        ans.add(i); 
    }
   }
   return ans ; 

        
    }
}