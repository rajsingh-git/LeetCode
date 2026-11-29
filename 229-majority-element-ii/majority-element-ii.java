class Solution {
    public List<Integer> majorityElement(int[] nums) {
        Arrays.sort(nums);
        ArrayList<Integer> ans = new ArrayList<>();

        int n = nums.length;
        int threshold = n / 3;

        int st = 0;
        for (int i = 1; i <= n; i++) {
            if (i == n || nums[i] != nums[st]) {
                int count = i - st;
                if (count > threshold) {
                    ans.add(nums[st]);
                }
                st = i;
            }
        }
        return ans;
    }
}