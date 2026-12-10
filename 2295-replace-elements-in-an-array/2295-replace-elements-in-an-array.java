class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer> map = new HashMap<>();
        int n = nums.length;
        int m = operations.length;
        for(int i=m-1;i>=0;i--){
            map.put(operations[i][0],map.getOrDefault(operations[i][1],operations[i][1]));
        }
        for(int i=0;i<n;i++){
            nums[i] = map.getOrDefault(nums[i],nums[i]);
        }
        return nums;
    }
}