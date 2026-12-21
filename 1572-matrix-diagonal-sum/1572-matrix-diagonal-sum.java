class Solution {
    public int diagonalSum(int[][] mat) {
        int sum=0;
        int n=mat.length;
        int k=0;
        for(int i=0;i<mat.length;i++){
                    sum=sum+mat[i][k];
                    k++;
                
        }
        int j=mat.length-1;
        for(int i=0;i<mat.length;i++){
                    sum=sum+mat[i][j];
                    j--;
            
        }
        if(n%2!=0){
            return sum-mat[n/2][n/2];
        }
        return sum;
    }
}