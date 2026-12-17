class Solution {
    public boolean checkIfPangram(String sentence) {
        int l = sentence.length();
        sentence = sentence.toLowerCase();
        HashSet<Character> h = new HashSet<>();
        for (int i = 0; i < l; i++) {
            char ch = sentence.charAt(i);
            if (ch >= 'a' && ch <= 'z') {
                h.add(ch);
            }
        }
        if (h.size() == 26) {
            return true;
        }
        return false;
    }
}