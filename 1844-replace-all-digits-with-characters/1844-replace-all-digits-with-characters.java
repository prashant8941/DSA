class Solution {
    public String replaceDigits(String s) {
        int n = s.length(); 
        if( n == 1 ){
            return s; 
        }
        StringBuilder sb = new StringBuilder(); 
        for( int i = 1 ;i < n ;i+=2){
            int val = s.charAt(i)-'0'; 
            char ch = s.charAt(i-1); 
            sb.append(ch); 
            char dd = (char) (ch+val); 
            sb.append(dd); 



        }
    if( n% 2!= 0 ){
        sb.append(s.charAt(n-1)); 
    }
        return sb.toString(); 
        
    }
}