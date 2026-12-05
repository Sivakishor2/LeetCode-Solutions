class Solution {
    public boolean canMakeArithmeticProgression(int[] arr) {
        int l = arr.length;
        Arrays.sort(arr);
        if (l == 2) {
            return true;
        }
        int step = arr[1] - arr[0];
        int sub = 0;
        for (int i = 2; i < l; i++) {
            int s = arr[i] - arr[i - 1];
                if (s != step) {
                    return false;
                }
            sub += s;
        }
        return true;
    }
}