class Solution {
    public int arithmeticTriplets(int[] nums, int diff) {
        int counter = 0;
        int l = nums.length;
        for (int i = 0; i < l; i++) {
            for (int j = i + 1; j < l; j++) {
                for (int k = j + 1; k < l; k++) {
                    if (nums[k] - nums[j] == diff && nums[j] - nums[i] == diff) {
                        counter++;
                    }
                }
            }
        }
        return counter;
    }
}