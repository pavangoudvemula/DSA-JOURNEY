//73. Set Matrix Zeroes
// APPROACH: using first row and dirst coloumn as pointers , whenever a cell is  zero we make only the first row that j th cloumn to zero and first coloumn to ith  row to zero for every cell we do this except the first row and first coloumn before doing this markings we check whether already zeroes are present in that cell in that row and coloumn 
//after doing markings we iterate the every cell except first row and first coloumn we check wheteher it associated row jth cloumn is zero or its asscoiated coloumn ith row  cell is zero if yes we make the cell i,j to zero we do this for remaing at last we make first row zero if first row contains zero at first similarly first coloumn as well

class Solution {
    public void setZeroes(int[][] matrix) {
        boolean firstrow=false;
        boolean firstcol=false;
        for(int i=0;i<matrix[0].length;i++){
            if(matrix[0][i]==0){
                firstrow=true;
            }
        }
        for(int i=0;i<matrix.length;i++){
            if(matrix[i][0]==0){
                firstcol=true;
            }
        }
        for(int i=1;i<matrix.length;i++){
            for(int j=1;j<matrix[i].length;j++){
                if(matrix[i][j]==0){
                    matrix[i][0]=0;
                    matrix[0][j]=0;
                }
            }
        }
        
        for(int i=1;i<matrix.length;i++){
            for(int j=1;j<matrix[i].length;j++){
                if(matrix[i][0]==0 || matrix[0][j]==0){
                  matrix[i][j]=0;
                }
            }
        }
         if(firstrow){
            for(int i=0;i<matrix[0].length;i++){
                matrix[0][i]=0;
            
        }
         }
       
       if(firstcol){
        for(int i=0;i<matrix.length;i++){
            matrix[i][0]=0;
        }

       }
       
        
        
    }
}