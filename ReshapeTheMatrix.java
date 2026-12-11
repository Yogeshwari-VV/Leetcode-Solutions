class Solution {
    public int[][] matrixReshape(int[][] mat, int r, int c) {
        int m = mat.length; // no. of rows
        int n = mat[0].length; // no. of cols in row i
        if(m*n != r*c)
            return mat;
        int[][] res = new int[r][c];

        for(int i=0;i<m*n;i++){
            int oldRow = i / n;
            int oldCol = i % n;
            int newRow = i / c;
            int newCol = i % c;

            res[newRow][newCol] = mat[oldRow][oldCol];
        }
        return res;
    }
}