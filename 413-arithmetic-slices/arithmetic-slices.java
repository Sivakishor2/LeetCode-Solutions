class Solution {
    public int numberOfArithmeticSlices(int[] nums) {
        int l = nums.length;
        if (l < 3) {
            return 0;
        }
        int count = 0;
        int streak =0;
        int i = 0;
        int j = 1;
        for (int k = j + 1; k < l; k++) {
            int d = nums[j] - nums[i];
            int s = nums[k] - nums[j];
            if (s == d) {
                streak++;
                count += streak;
            }
            else{
                streak = 0;
            }
            i++;
            j++;
        }
        return count;
    }
}