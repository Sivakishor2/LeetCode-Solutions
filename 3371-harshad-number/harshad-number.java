class Solution {
    public int sumOfTheDigitsOfHarshadNumber(int x) {
        int orginal = x;
        int sum = 0;
        int ans = -1;
        while(x>0){
            int rem = x%10;
            sum = sum+rem;
            x = x/10;
        }
        if(orginal%sum == 0){
            ans = sum;
        }
        return ans;
    }
}