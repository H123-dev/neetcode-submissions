class Solution {
    Set<List<Integer>> result;
    int [] arr;
    int target;

    public List<List<Integer>> combinationSum2(int[] nums, int target) {
        this.result = new HashSet<>();
        Arrays.sort(nums);
        this.arr = nums;
        this.target = target;
        List<Integer> soFar = new ArrayList<>();
        boolean inAllowed = true;
        backTrack(0, soFar, 0, true);
        return new ArrayList<List<Integer>>(this.result);
    }

    public void backTrack(int currIndex, List<Integer> soFar, int sumSoFar, boolean isIN) {
        if(currIndex>=this.arr.length || sumSoFar>=this.target) {
            if(sumSoFar==this.target)
                this.result.add(new ArrayList<Integer>(soFar));
            return;
        }
        
        //NOT IN
        backTrack(currIndex+1, soFar, sumSoFar, false);

        if(currIndex!=0&&this.arr[currIndex]==this.arr[currIndex-1]&&!isIN)
            return;

        //IN path
        int inSum = sumSoFar + this.arr[currIndex];
        soFar.add(this.arr[currIndex]);
        backTrack(currIndex+1, soFar, inSum, true);
        soFar.remove(Integer.valueOf(this.arr[currIndex]));

    }
}