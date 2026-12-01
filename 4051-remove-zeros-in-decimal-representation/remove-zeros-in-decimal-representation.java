class Solution {
    public long removeZeros(long n) {
        String s2 = Long.toString(n);
        StringBuilder sb = new StringBuilder();
        
        for (int i = 0; i < s2.length(); i++) {
            if (s2.charAt(i) != '0') {
                sb.append(s2.charAt(i));
            }
        }
        
        return Long.parseLong(sb.toString());
    }
}