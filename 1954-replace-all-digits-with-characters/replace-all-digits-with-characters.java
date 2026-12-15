class Solution {
    public String replaceDigits(String s) {
        int l = s.length();
        int num = 97;
        StringBuilder sb = new StringBuilder(s);
        for(int i=0;i<l;i++){
            char ch = s.charAt(i);
            if (Character.isDigit(ch)){
                char letter = (char) (s.charAt(i - 1) + (ch - '0'));
                sb.setCharAt(i, letter);
            }
        }
        return sb.toString();
    }
}