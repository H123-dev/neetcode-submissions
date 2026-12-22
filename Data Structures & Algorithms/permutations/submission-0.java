class Solution {
    List<List<Integer>> result = new ArrayList<>();
    int [] arr;

    public List<List<Integer>> permute(int[] nums) {
        this.arr = nums;
        List<Integer> soFar = new ArrayList<>();
        List<Integer> left = new ArrayList<>();
        for(int i = 0; i<nums.length;i++)
            left.add(i);
        for(int i = 0; i<nums.length ;i++) {
            backTrack(i, soFar, left);
            left.add(Integer.valueOf(i));
        }
        return this.result;
    }

    public void backTrack(int currIndex, List<Integer> soFar, List<Integer> left) {
        int currVal = this.arr[currIndex];
        soFar.add(currVal);
        left.remove(Integer.valueOf(currIndex));
        if(left.size()==0) {
            result.add(new ArrayList<>(soFar));
        }
        int saveSize = left.size();
        while(saveSize>0) {
            int nextIndex = left.get(0);
            backTrack(nextIndex, soFar, left);
            left.add(Integer.valueOf(nextIndex));
            saveSize--;
        }
        soFar.remove(Integer.valueOf(this.arr[currIndex]));
    }
}
