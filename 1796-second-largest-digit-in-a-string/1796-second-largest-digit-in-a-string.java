class Solution {
    public int secondHighest(String s) {
        int max = -1 ; 
        int smax = -1 ; 
        int n = s.length(); 
        for( int i = 0; i < n ;i++){
            char ch = s.charAt(i); 
           if( ch >= '0' && ch<= '9'){
            int ele = ch-'0'; 
            if( ele > max ){
                smax = max ; 
                max =ele ; 
                
            }
            if( ele > smax && ele < max ){
                smax = ele ; 
            }

           }
        }
        return smax ; 
        
    }
}