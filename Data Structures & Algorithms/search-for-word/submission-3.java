class Solution {
    //better way then a set of seen solu 

    char [] [] board;
    String word;
    
    public boolean exist(char[][] board, String word) {
        this.board = board;
        this.word = word;
        for(int i = 0 ; i<board.length ;i++) {
            for(int j = 0; j<board[i].length ;j++) {
                if(board[i][j]==word.charAt(0))
                    if(backTrack(i,j,0))
                        return true;
            }
        }
        return false;
    }

    public boolean backTrack(int currIndexI, int currIndexJ, int currIndexWord) {
        if(currIndexWord==this.word.length())
            return true;
        if(!isIn(currIndexI,currIndexJ))
            return false;
        char currLetter = this.board[currIndexI][currIndexJ];
        char wantedLetter = this.word.charAt(currIndexWord);
        if(currLetter=='!' || currLetter!=wantedLetter)//the first check is redundent but reads good
            return false;
        currIndexWord++;
        this.board[currIndexI][currIndexJ] = '!'; 
        boolean result =  backTrack(currIndexI-1,currIndexJ,currIndexWord) //up
            || backTrack(currIndexI+1,currIndexJ,currIndexWord) //down
            || backTrack(currIndexI,currIndexJ+1,currIndexWord) //right
            || backTrack(currIndexI,currIndexJ-1,currIndexWord); //left
        this.board[currIndexI][currIndexJ] = currLetter;
        return result;
    }

    public boolean isIn(int i , int j) {
        return i>=0&&i<this.board.length&&j>=0&&j<this.board[i].length;
    }
}
