class Solution {
    public boolean divisorGame(int n) {
        if( n == 1 )return false ; 
        boolean alice = true ; 
        while( n != 0 ){
            if( n <= 2 && alice ){
                return true ; 
            }else if( n <= 2 && alice == false ){
                return false ; 
            }
            if( alice){
                alice = false ; 
            }else if( alice == false ){
                alice = true ; 
            }
            n= n-1  ; 

        }
        return false ; 
        
    }
}