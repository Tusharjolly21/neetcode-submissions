class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        int startRow = 0;
        int startCol = 0;
        int endCol = matrix[0].length-1;
        int endRow = matrix.length-1;
        List<Integer> ans = new ArrayList<>();

        while (startRow <= endRow && startCol <= endCol) {
            for (int i = startCol; i <= endCol; i++) {
                ans.add(matrix[startRow][i]);
            }
            startRow++;

            for (int j = startRow; j <= endRow; j++) {
                ans.add(matrix[j][endCol]);
            }
            endCol--;
            if (startRow <= endRow) {
                for (int i = endCol; i >= startCol; i--) {
                    ans.add(matrix[endRow][i]);
                }
                endRow--;
            }

            if (startCol <= endCol) {
                for (int j = endRow; j >= startRow; j--) {
                    ans.add(matrix[j][startCol]);
                }
                startCol++;
            }
        }
        return ans;
    }
}
