class Solution {
    public String minWindow(String s, String t) {
        if(t.length()>s.length())
            return "";
        Map<Character, Integer> charCount = new HashMap<>();
        for(int i = 0 ; i<t.length() ;i++) {
            charCount.put(t.charAt(i), charCount.getOrDefault(t.charAt(i),0)+1);
        }
        int startMatch = -1;
        int endMatch = -1;
        int start = 0;
        int end = 0;
        int soFar = 0;
        Map<Character,Integer> currCharCount = new HashMap<>();
        while(end<s.length()) {
            while(end<s.length() && soFar<t.length()) {
                char currChar = s.charAt(end);
                if(charCount.containsKey(currChar)) {
                    if(currCharCount.getOrDefault(currChar,0)<charCount.get(currChar))
                        soFar++;
                    currCharCount.put(currChar, currCharCount.getOrDefault(currChar,0)+1);
                }
                end++;
            }
            if(soFar<t.length()) {
                //exit the loop since no matches were found
                break;
            }
            //match found lets see how much can we shrink it
            char currWindowFoundChar = s.charAt(start);
            while(start<end&&(
                !charCount.containsKey(currWindowFoundChar) ||
                currCharCount.get(currWindowFoundChar)>charCount.get(currWindowFoundChar))
                ) {
                
                if(currCharCount.containsKey(currWindowFoundChar))
                    currCharCount.put(currWindowFoundChar, currCharCount.get(currWindowFoundChar)-1);
                start++;
                currWindowFoundChar = s.charAt(start);
            }
                int currLength = end-start;
                int matchLength = endMatch - startMatch;
                if(startMatch==-1 || currLength<matchLength) {
                    startMatch = start;
                    endMatch = end;
                }

            //shrink by 1 so a new window can be found
            start++;
            soFar--;
            currCharCount.put(currWindowFoundChar, currCharCount.get(currWindowFoundChar)-1);
        }
        if(startMatch==-1)
            return "";
        return s.substring(startMatch,endMatch);
    }
}
