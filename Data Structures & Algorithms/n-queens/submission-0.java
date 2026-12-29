class Solution {
    List<List<String>> result;
    int n;
    StringBuilder sb;

    public List<List<String>> solveNQueens(int n) {
        this.result = new ArrayList<>();
        this.n = n;
        this.sb = new StringBuilder();
        for(int i = 0; i<n ; i++)
            sb.append('.');
        for(int j = 0 ;j<n ;j++) {
            Set<Integer> nogoZoneD1 = new HashSet<>();
            Set<Integer> nogoZoneD2 = new HashSet<>();
            Set<Integer> nogoZoneC = new HashSet<>();
            nogoZoneC.add(j);
            nogoZoneD1.add(j);
            nogoZoneD2.add(j);
            sb.setCharAt(j,'Q');
            List<String> soFar = new ArrayList<>();
            soFar.add(sb.toString());
            sb.setCharAt(j,'.');
            backTrack(0, nogoZoneC, nogoZoneD1, nogoZoneD2, soFar);
        }
        return this.result;
    }

    public void backTrack(int currI, Set<Integer> nogoZoneC, Set<Integer>nogoZoneD1, Set<Integer>nogoZoneD2, List<String> soFar) {
        if(currI==this.n-1) {
            this.result.add(new ArrayList<>(soFar));
            return;
        }
        for(int j = 0; j<this.n ;j++) {
            int d1 = j-(currI+1);
            int d2 = j+(currI+1);
            if(nogoZoneC.contains(j)||nogoZoneD1.contains(d1)||nogoZoneD2.contains(d2))
                continue;
            Set<Integer> currSetC = new HashSet<>(nogoZoneC);
            currSetC.add(j);
            Set<Integer> currSetD1 = new HashSet<>(nogoZoneD1);
            currSetD1.add(d1);
            Set<Integer> currSetD2 = new HashSet<>(nogoZoneD2);
            currSetD2.add(d2);
            this.sb.setCharAt(j,'Q');
            String s = sb.toString();
            List<String> currList = new ArrayList<>(soFar);
            currList.add(s);
            this.sb.setCharAt(j,'.');
            backTrack(currI+1, currSetC, currSetD1, currSetD2, currList);
        }
    }
}
