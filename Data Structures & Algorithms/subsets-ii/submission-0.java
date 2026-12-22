class Solution {
    List<List<Integer>> result;
    int [] arr;

    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        this.arr = nums;
        this.result = new ArrayList<>();
        List<Integer> soFar = new ArrayList<>();
        backTrack(0, soFar, false);
        return this.result;
    }

    public void backTrack(int currIndex, List<Integer> soFar, boolean dupSkip) {
        if(currIndex>=this.arr.length) {
            this.result.add(new ArrayList<>(soFar));
            return;
        }
        
        // skip next IN if same value to avoid dups since we want to walk a NOT IN path for currValue
        boolean currDupSkip = currIndex+1<this.arr.length&&this.arr[currIndex]==this.arr[currIndex+1];

        //NOT IN
        backTrack(currIndex+1, soFar, currDupSkip); 

        if(dupSkip)
            return;

        //IN
        soFar.add(this.arr[currIndex]);
        backTrack(currIndex+1, soFar, false);
        soFar.remove(Integer.valueOf(this.arr[currIndex]));
    }
}
