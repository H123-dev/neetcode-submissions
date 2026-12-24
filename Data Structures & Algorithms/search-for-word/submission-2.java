class Solution {
    char [] [] board;
    String word;
    
    public boolean exist(char[][] board, String word) {
        this.board = board;
        this.word = word;
        Set<String> seen = new HashSet<>();//since its a fixed input string is ok i suppose for better code a Tuple class will be better 
        for(int i = 0 ; i<board.length ;i++) {
            for(int j = 0; j<board[i].length ;j++) {
                if(board[i][j]==word.charAt(0))
                    if(backTrack(i,j,0,seen))
                        return true;
            }
        }
        return false;
    }

    public boolean backTrack(int currIndexI, int currIndexJ, int currIndexWord, Set<String> seen) {
        if(currIndexWord==this.word.length())
            return true;
        if(!isIn(currIndexI,currIndexJ))
            return false;
        String spot = currIndexI + "," + currIndexJ;
        if(seen.contains(spot))
            return false;
        char currLetter = this.board[currIndexI][currIndexJ];
        char wantedLetter = this.word.charAt(currIndexWord);
        if(currLetter!=wantedLetter)
            return false;
        seen.add(spot);
        currIndexWord++;
        boolean result =  backTrack(currIndexI-1,currIndexJ,currIndexWord,seen) //up
            || backTrack(currIndexI+1,currIndexJ,currIndexWord,seen) //down
            || backTrack(currIndexI,currIndexJ+1,currIndexWord,seen) //right
            || backTrack(currIndexI,currIndexJ-1,currIndexWord,seen); //left
        seen.remove(spot);
        return result;
    }

    public boolean isIn(int i , int j) {
        return i>=0&&i<this.board.length&&j>=0&&j<this.board[i].length;
    }
}
