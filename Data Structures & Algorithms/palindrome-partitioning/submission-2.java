class Solution {
    String st;
    List<List<String>> result;

    private boolean isPali(int l, int r) {
        while (l < r) {
            if (this.st.charAt(l) != this.st.charAt(r)) {
                return false;
            }
            l++;
            r--;
        }
        return true;
    }

    public List<List<String>> partition(String s) {
        this.st = s;
        this.result = new ArrayList<>();
        List<String> soFar = new ArrayList<>();
        backTrack(0, 1, soFar);
        return this.result;
    }

    public void backTrack(int start, int end, List<String> soFar) {
        if(end==this.st.length()) {
            if(isPali(start, end-1)) {
                String subString = this.st.substring(start, end);
                soFar.add(subString);
                result.add(new ArrayList<>(soFar));
                soFar.remove(soFar.size()-1);
            }
            return;
        }

        if(isPali(start,end-1))
        {
            String subString = this.st.substring(start, end);
            soFar.add(subString);
            backTrack(end, end+1, soFar);
            soFar.remove(soFar.size()-1);
        }

        backTrack(start, end+1, soFar);
    }
}
