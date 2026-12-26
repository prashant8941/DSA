class Solution {
    public String resultingString(String s) {
        Stack<Character>st = new Stack<>(); 

        for( char ch : s.toCharArray()){
            if(! st.isEmpty()){
                char pk = st.peek();
                char a = (char)pk+1 == 123 ? 'a': (char)(pk+1) ; 
                char b  =(char) ch+1 == 123 ?'a': (char)(ch+1) ; 
            
            
                if(ch== a  || b ==pk ){
                    st.pop(); 
                }else{
                    st.push(ch); 
                }
            }else{
                st.push(ch); 
            }
        }
        StringBuilder sb = new StringBuilder(); 
        while( !st.isEmpty()){
            sb.append(st.pop()); 
        }
        return sb.reverse().toString(); 
        
    }
}