class Solution {
    Set<String> result;
    int ogN;

    public List<String> generateParenthesis(int n) {
        this.result = new HashSet<>();
        StringBuilder soFar = new StringBuilder("(");
        this.ogN = n;
        backTrack(1, 0, soFar);
        return new ArrayList<>(this.result);
    }

    public void backTrack(int opendSoFar, int closedSoFar, StringBuilder soFar) {
        if(opendSoFar==this.ogN&&closedSoFar==this.ogN) {
            this.result.add(soFar.toString());
            return;
        }

        //OPEN path
        if(opendSoFar<this.ogN) {
            soFar.append('(');
            backTrack(opendSoFar+1, closedSoFar, soFar);
            soFar.deleteCharAt(soFar.length()-1);
        }

        //CLOSE path
        if(closedSoFar<this.ogN) {
            //make sure no )(
            if(opendSoFar<=closedSoFar) {
                return;
            }
            soFar.append(')');
            backTrack(opendSoFar, closedSoFar+1, soFar);
            soFar.deleteCharAt(soFar.length()-1);
        }
    }
}
