class Solution {
    HashMap<Character,String> mapper;
    List<String> result;
    String digits;

    public void initMapper() {
        this.mapper = new HashMap<>();
        this.mapper.put('2', "abc");
        this.mapper.put('3', "def");
        this.mapper.put('4', "ghi");
        this.mapper.put('5', "jkl");
        this.mapper.put('6', "mno");
        this.mapper.put('7', "pqrs");
        this.mapper.put('8', "tuv");
        this.mapper.put('9', "wxyz");
    }
    public List<String> letterCombinations(String digits) {
        if(digits.length()==0)
            return new ArrayList<String>();
        initMapper();   
        this.result = new ArrayList<>();
        this.digits = digits;
        StringBuilder soFar = new StringBuilder();
        backTrack(0, soFar);
        return this.result;
    }

    public void backTrack(int currIndex, StringBuilder soFar) {
        if(currIndex>=this.digits.length()) {
            this.result.add(soFar.toString());
            return;
        }

        //each digit has 3 meanings except 7 and 9
        String meanings = this.mapper.get(this.digits.charAt(currIndex));

        //Meaning 1
        char meaning1 = meanings.charAt(0);
        soFar.append(meaning1);
        backTrack(currIndex+1, soFar);
        soFar.deleteCharAt(soFar.length()-1);

        //Meaning 2
        char meaning2 = meanings.charAt(1);
        soFar.append(meaning2);
        backTrack(currIndex+1, soFar);
        soFar.deleteCharAt(soFar.length()-1);

        //Meaning 3
        char meaning3 = meanings.charAt(2);
        soFar.append(meaning3);
        backTrack(currIndex+1, soFar);
        soFar.deleteCharAt(soFar.length()-1);

        //in case meaning 4 exists
        if(meanings.length()==4) {
            char meaning4 = meanings.charAt(3);
            soFar.append(meaning4);
            backTrack(currIndex+1, soFar);
            soFar.deleteCharAt(soFar.length()-1); 
        }
    }
}
