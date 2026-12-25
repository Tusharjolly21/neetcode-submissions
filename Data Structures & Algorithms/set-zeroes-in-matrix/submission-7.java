class Solution {
    public void setZeroes(int[][] matrix) {

        int n = matrix.length;
        int m = matrix[0].length;

        boolean firstRow = false;
        boolean firstCol = false;

        // STEP 1: Find zeroes and mark rows/columns
        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){

                if(matrix[i][j] == 0){

                    if(i == 0) firstRow = true;
                    if(j == 0) firstCol = true;

                    matrix[0][j] = 0;
                    matrix[i][0] = 0;
                }
            }
        }

        // STEP 2: Make remaining cells zero using markers
        for(int i = 1; i < n; i++){
            for(int j = 1; j < m; j++){

                if(matrix[0][j] == 0 || matrix[i][0] == 0){
                    matrix[i][j] = 0;
                }
            }
        }

        // STEP 3: Handle first row
        if(firstRow){
            for(int j = 0; j < m; j++){
                matrix[0][j] = 0;
            }
        }

        // STEP 4: Handle first column
        if(firstCol){
            for(int i = 0; i < n; i++){
                matrix[i][0] = 0;
            }
        }
    }
}