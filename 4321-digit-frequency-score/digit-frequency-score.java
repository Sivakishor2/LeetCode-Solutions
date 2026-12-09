class Solution {
    public int digitFrequencyScore(int n) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int org = n;

        while (org > 0) {
            int digit = org % 10;
            map.put(digit, map.getOrDefault(digit, 0) + 1);
            org /= 10;
        }

        int sum = 0;
        for (int digit : map.keySet()) {
            sum += digit * map.get(digit);
        }

        return sum;
    }
}