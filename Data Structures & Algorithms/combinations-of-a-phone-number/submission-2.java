//alt solution assuming each digits meaning CAP at 4 so o() wont change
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

        String meanings = this.mapper.get(this.digits.charAt(currIndex));

        //go over every meaning per digit
        for(int i = 0; i<meanings.length();i++) {
            char meaning = meanings.charAt(i);
            soFar.append(meaning);
            backTrack(currIndex+1, soFar);
            soFar.deleteCharAt(soFar.length()-1);
        }
    }
}
