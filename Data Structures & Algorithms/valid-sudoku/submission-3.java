class Solution {
    public boolean isValidSudoku(char[][] board) {
        Set<Character> duplicatesDetector = new HashSet<>();
        for(int i = 0; i < 9; i++){
            for(int j = 0; j < 9; j++){
                if(duplicatesDetector.contains(board[i][j])) return false;
                if(board[i][j] != '.') duplicatesDetector.add(board[i][j]);
            }
            duplicatesDetector.clear();
        }
        for(int i = 0; i < 9; i++){
            for(int j = 0; j < 9; j++){
                if(duplicatesDetector.contains(board[j][i])) return false;
                if(board[j][i] != '.') duplicatesDetector.add(board[j][i]);
            }
            duplicatesDetector.clear();
        }

        for(int k = 0; k < 7; k += 3){
            for(int l = 0; l < 7; l += 3){
                for(int i = 0; i < 3; i++){
                    for(int j = 0; j < 3; j++){
                        if(duplicatesDetector.contains(board[i + k][j + l])) return false;
                        if(board[i + k][j + l] != '.') duplicatesDetector.add(board[i + k][j + l]);
                    }
                }
                duplicatesDetector.clear();
            }
        }

        return true;
    }
}
