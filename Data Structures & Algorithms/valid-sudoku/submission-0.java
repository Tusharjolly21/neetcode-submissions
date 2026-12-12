class Solution {
    public boolean isValidSudoku(char[][] board) {
        for(int row = 0;row<9;row++){
            HashSet<Character> set = new HashSet<>();
            for(int col = 0;col<9;col++){
                if(board[row][col]=='.') continue;
                if(set.contains(board[row][col])) return false;
                set.add(board[row][col]);
            }
        }
        for(int col = 0;col<9;col++){
            HashSet<Character> set = new HashSet<>();
            for(int row = 0;row<9;row++){
                if(board[row][col]=='.') continue;
                if(set.contains(board[row][col])) return false;
                set.add(board[row][col]);
            }
        }
        for(int startRow = 0;startRow<9;startRow+=3){
            for(int startCol = 0;startCol<9;startCol+=3){
                HashSet<Character> set = new HashSet<>();
                for(int i = 0;i<3;i++){
                    for(int j = 0;j<3;j++){
                        char num = board[startRow+i][startCol+j];
                        if(num=='.') continue;
                        if(set.contains(num))return false;
                        set.add(num);
                    }
                }
            }
        }
        return true;
    }
}
