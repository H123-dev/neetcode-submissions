class Solution {
    Set<List<Integer>> result;
    int [] arr;
    int target;

    public List<List<Integer>> combinationSum(int[] nums, int target) {
        this.result = new HashSet<>();
        this.arr = nums;
        this.target = target;
        List<Integer> soFar = new ArrayList<>();
        backTrack(0, soFar, 0);
        return new ArrayList<List<Integer>>(this.result);
    }

    public void backTrack(int currIndex, List<Integer> soFar, int sumSoFar) {
        if(currIndex>=this.arr.length || sumSoFar>=this.target) {
            if(sumSoFar==this.target)
                this.result.add(new ArrayList<Integer>(soFar));
            return;
        }

        //NOT IN
        backTrack(currIndex+1, soFar, sumSoFar);

        //IN path
        int inSum = sumSoFar + this.arr[currIndex];
        soFar.add(this.arr[currIndex]);
        backTrack(currIndex, soFar, inSum);
        soFar.remove(Integer.valueOf(this.arr[currIndex]));

    }
}
