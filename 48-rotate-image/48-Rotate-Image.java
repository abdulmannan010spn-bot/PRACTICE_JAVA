class Solution {
    public void rotate(int[][] matrix) {
        
        int n = matrix.length;
        for(int i=0; i<n-1; i++){
            for(int j =i+1; j<n; j++){
                swap(matrix,i,j,j,i);
            }
        }

        for(int i=0; i<n; i++){
            for (int j = 0; j < n / 2; j++) {
            int temp = matrix[i][j];
            matrix[i][j] = matrix[i][n - 1 - j];
            matrix[i][n - 1 - j] = temp;
        }
    }
}

    public void swap(int[][] matrix, int i , int j ,int x, int y){
        int temp = matrix[i][j];
        matrix[i][j] = matrix[x][y];
        matrix[x][y] = temp;
    }
}