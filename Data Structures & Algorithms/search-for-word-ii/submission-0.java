class Solution {
    Set<String> foundWords = new HashSet<>();
    char [] [] b;

    public boolean isIn(int i, int j) {
        return i>=0 && i<this.b.length && j>=0 && j<this.b[i].length;
    }
    public List<String> findWords(char[][] board, String[] words) {
        Set<String> s = new HashSet<>();
        this.b = board;
        PrefixTree trie = new PrefixTree();
        for(int i = 0;i<words.length;i++) {
            trie.insert(words[i]);
        }
        for(int i = 0; i<this.b.length;i++) {
            for(int j = 0; j<this.b[i].length ; j++) {
                findWords(i,j,trie,new StringBuilder(),new HashSet(s));
            }
        }
        return new ArrayList(this.foundWords);
    }

    public void findWords(int currIndexI, int currIndexJ, PrefixTree currTrie, StringBuilder soFar, Set seen)
    {
        int spot = this.b[currIndexI][currIndexJ]-'a';
        String tuple = currIndexI +"," + currIndexJ;
        if(currTrie==null || currTrie.currLetters[spot]==0 || seen.contains(tuple))
            return;
        soFar.append((char)(spot+'a'));
        seen.add(tuple);
        if(currTrie.currLetters[spot]==2) {
            this.foundWords.add(soFar.toString());
        }
        if(isIn(currIndexI+1, currIndexJ)) {
            findWords(currIndexI+1, currIndexJ, currTrie.nextLetters[spot], soFar, seen);
        }
        if(isIn(currIndexI, currIndexJ+1)) {
            findWords(currIndexI, currIndexJ+1, currTrie.nextLetters[spot], soFar, seen);
        }
        if(isIn(currIndexI-1, currIndexJ)) {
            findWords(currIndexI-1, currIndexJ, currTrie.nextLetters[spot], soFar, seen);
        }
        if(isIn(currIndexI, currIndexJ-1)) {
            findWords(currIndexI, currIndexJ-1, currTrie.nextLetters[spot], soFar, seen);
        }
        soFar.deleteCharAt(soFar.length() - 1);
        seen.remove(tuple);
    }
}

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
