class PrefixTree {

    //0 - not here 1 here 2 end

    int [] currLetters;
    PrefixTree [] nextLetters;

    public PrefixTree() {
        this.currLetters = new int [26];
        this.nextLetters = new PrefixTree [26];
    }

    public void insert(String word) {
        insert(word,0);
    }

    public void insert(String word, int currIndex) {
        int spot = word.charAt(currIndex)-'a';
        if(this.currLetters[spot]==0)
            this.currLetters[spot] =1;
        if(this.currLetters[spot]==1 && currIndex==word.length()-1) {
            this.currLetters[spot] =2;
        }
        if(currIndex==word.length()-1)
            return;
        PrefixTree nextTree = this.nextLetters[spot];
        if(nextTree==null)
        {
            nextTree = new PrefixTree();
            this.nextLetters[spot] = nextTree;
        }
        nextTree.insert(word,currIndex+1);
    }

    public boolean search(String word) {
        return checkWord(word, 0);
    }

    public boolean checkWord(String word, int currIndex) {
        if(currIndex>=word.length())
            return false;
        int spot = word.charAt(currIndex)-'a';
        if(this.currLetters[spot] == 2 && currIndex == word.length()-1)
            return true;
        if(this.currLetters[spot]==0)
            return false;
        return this.nextLetters[spot] != null && this.nextLetters[spot].checkWord(word, currIndex+1);
    }

    public boolean startsWith(String prefix) {
        return checkPrefix(prefix, 0);
    }

    public boolean checkPrefix(String prefix, int currIndex) {
        int spot = prefix.charAt(currIndex)-'a';
        if(this.currLetters[spot]<=0)
            return false;
        if(currIndex+1>=prefix.length())
            return true;
        return this.nextLetters[spot] != null && this.nextLetters[spot].checkPrefix(prefix, currIndex+1);
    }
}
