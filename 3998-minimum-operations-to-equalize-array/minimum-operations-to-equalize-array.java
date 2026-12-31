class Solution {
    public int minOperations(int[] nums) {
        int st = nums[0];
        for(int i=1;i<nums.length;i++) {
            if(st != nums[i]) {
                return 1;
            }
        }
        return 0;
    }
}