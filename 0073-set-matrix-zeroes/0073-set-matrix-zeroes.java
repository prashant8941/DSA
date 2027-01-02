class Solution {
    public void setZeroes(int[][] matrix) {
        int n = matrix.length ; 
        int m = matrix[0].length ; 
        HashSet<Integer>row = new HashSet<>(); 
        HashSet<Integer>col = new HashSet<>(); 
        for( int i = 0 ;i < n;i++){
            for(int j = 0;j < m ;j++){
                if( matrix[i][j] == 0 ){
                    row.add(i); 
                    col.add(j); 
                }
            }
        }
        for( int ele : row){
            for( int i = 0 ; i < m;i++){
                matrix[ele][i] =0 ; 
            }
        }
        for( int ele : col ){
            for( int i = 0 ;i < n ;i++){
                matrix[i][ele] = 0 ; 
            }
        }
        
    }
}