class Solution {
    public int smallestNumber(int n) {
        int count =0;
        while(n>0){
            count++;
           n = n >>> 1;
        }
        int ans = (int) Math.pow(2, count);
        return ans-1;
    }
}