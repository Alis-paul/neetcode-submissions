class Solution {
    public boolean isValidSudoku(char[][] board) {
        for(int i = 0;i<9;i++){
            HashSet<Character> setr = new HashSet<>();
            for(int j = 0;j<9;j++){
                
                    if(board[i][j]=='.'){continue;}
                    if(setr.contains(board[i][j])){
                    return false;}
                    else{setr.add(board[i][j]);}
                
            }
        }
        //column
        for(int i = 0;i<9;i++){
            HashSet<Character> setc = new HashSet<>();
            for(int j = 0;j<9;j++){
                    if(board[j][i]=='.'){continue;}
                    if(setc.contains(board[j][i])){
                    return false;}
                    else{setc.add(board[j][i]);}
                
            }
        }
        // squares
HashMap<Integer, HashSet<Character>> map = new HashMap<>();

for (int i = 0; i < 9; i++) {

    int square = (i / 3) * 3 + (i % 3);

    map.put(square, new HashSet<>());

    int startRow = (square / 3) * 3;
    int startCol = (square % 3) * 3;

    for (int r = startRow; r < startRow + 3; r++) {
        for (int c = startCol; c < startCol + 3; c++) {

            char ch = board[r][c];

            if (ch == '.') continue;

            if (map.get(square).contains(ch)) {
                return false;
            }

            map.get(square).add(ch);
        }
    }
}
return true;
    }
}
