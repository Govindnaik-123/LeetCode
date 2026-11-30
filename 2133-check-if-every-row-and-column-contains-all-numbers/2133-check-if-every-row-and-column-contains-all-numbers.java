class Solution {
    public boolean checkValid(int[][] matrix) {
        int n=matrix.length;
        for(int i=0;i<n;i++){
            HashSet<Integer>a=new HashSet<>();
            HashSet<Integer>b=new HashSet<>();
            for(int j=0;j<n;j++){
                if(!a.add(matrix[i][j]) || !b.add(matrix[j][i])){
                    return false;
                }
            }
        }
        return true;
    }
}