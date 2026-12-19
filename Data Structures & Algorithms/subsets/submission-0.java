class Solution {

    List<List<Integer>> result;
    int [] arr;

    public List<List<Integer>> subsets(int[] nums) {
        this.result = new ArrayList<>();
        this.arr = nums;
        List<Integer> trackSoFar = new ArrayList<>();
        backTrack(0, trackSoFar);
        return this.result;
    }

    public void backTrack(int currIndex, List<Integer> trackSoFar) {
        if(currIndex>=this.arr.length) {
            this.result.add(new ArrayList<Integer>(trackSoFar));
            return;
        }
        //NOT IN route
        backTrack(currIndex+1, trackSoFar);
        //IN route
        trackSoFar.add(this.arr[currIndex]);
        backTrack(currIndex+1, trackSoFar);
        trackSoFar.remove(Integer.valueOf(this.arr[currIndex]));

    }
}
