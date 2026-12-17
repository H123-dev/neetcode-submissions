class WordDictionary {

    //0 - not here 1 here 2 end

    int [] currLetters; // 0/1/2 so either its not here , passing here , ends here
    WordDictionary [] nextLetters; // each index represents the currLetters exact index nextLetters so for a at index 0 this will be as WordDict so after a we have the letters 0/1/2 and their next 

    public WordDictionary() {
        this.currLetters = new int [26];
        this.nextLetters = new WordDictionary [26];
    }

    public void addWord(String word) {
        addWord(word,0);
    }

    public void addWord(String word, int currIndex) {
        int spot = word.charAt(currIndex)-'a';
        if(this.currLetters[spot]==0)
            this.currLetters[spot] =1;
        if(this.currLetters[spot]==1 && currIndex==word.length()-1) {
            this.currLetters[spot] =2;
        }
        if(currIndex==word.length()-1)
            return;
        WordDictionary nextTree = this.nextLetters[spot];
        if(nextTree==null)
        {
            nextTree = new WordDictionary();
            this.nextLetters[spot] = nextTree;
        }
        nextTree.addWord(word,currIndex+1);
    }

    public boolean search(String word) {
        return search(word,0);
    }

    public boolean search(String word, int currIndex) {
        if(currIndex>=word.length())
            return false;
        char currLetter = word.charAt(currIndex);
        int spot = currLetter-'a';
        //handle end of word at a .
        if(currLetter == '.') {
            if(currIndex+1==word.length()) {
                for(int i = 0 ; i<26 ; i++) {
                    if(this.currLetters[i]==2)
                        return true;
                }
                return false;
            }
            //handle . mid word
            boolean isAnywhere = false;
            for(int i = 0 ; i<26&&!isAnywhere ; i++) {
                if(this.nextLetters[i]!=null)
                    isAnywhere = this.nextLetters[i].search(word,currIndex+1);
            }
            return isAnywhere;
        }
        if(this.currLetters[spot] == 2 && currIndex == word.length()-1)
            return true;
        if(this.currLetters[spot]==0)
            return false;
        return this.nextLetters[spot] != null && this.nextLetters[spot].search(word, currIndex+1);
    }
}
