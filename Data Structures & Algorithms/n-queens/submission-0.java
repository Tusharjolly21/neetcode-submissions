class Solution {
        HashSet<Integer> col = new HashSet<>();
        HashSet<Integer> leftDiagonal = new HashSet<>();
        HashSet<Integer> rightDiagonal = new HashSet<>();
        List<List<String>> ans = new ArrayList<>();
        public List<List<String>> solveNQueens(int n) {

        char[][] board = new char[n][n];

        for(char[] row: board){
            Arrays.fill(row,'.');
        }
        backtrack(0,n,board);
        return ans;
    }
    private void backtrack(int r, int n, char[][] board){
        if(r==n){
            List<String> copy = new ArrayList<>();
            for(char[] row: board){
                copy.add(new String(row));
            }
            ans.add(copy);
            return;
        }
        for(int c = 0;c<n;c++){
            if(col.contains(c) || leftDiagonal.contains(r+c) || rightDiagonal.contains(r-c)){
                continue;
            }
            col.add(c);
            leftDiagonal.add(r+c);
            rightDiagonal.add(r-c);
            board[r][c] = 'Q';

            backtrack(r+1,n,board);

            col.remove(c);
            leftDiagonal.remove(r+c);
            rightDiagonal.remove(r-c);
            board[r][c] = '.';
        }
    }

}
