class Solution {
    public int maximumStrongPairXor(int[] nums) {
        int l = nums.length;
        int ans = 0;
        for (int i = 0; i < l; i++) {
            for (int j = 0; j < l; j++) {
                int res = Math.abs(nums[i] - nums[j]);
                int min = Math.min(nums[i], nums[j]);
                if (res <= min) {
                    ans = Math.max(ans, nums[i] ^ nums[j]);
                }
            }
        }
        return ans;
    }
}