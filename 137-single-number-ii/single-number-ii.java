class Solution {
    public int singleNumber(int[] nums) {
        int l = nums.length;
        int ans =0;
        for(int i=0;i<l;i++){
            int count =0;
            for(int j=0;j<l;j++){
                if(nums[i]==nums[j]){
                    count++;
                }
            }
            if(count ==1){
                 ans = nums[i];
                 break;
            }
        }
        return ans;
    }
}