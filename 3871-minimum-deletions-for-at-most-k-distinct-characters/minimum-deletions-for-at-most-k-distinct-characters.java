class Solution {
    public int minDeletion(String s, int k) {
        Integer frequency[] = new Integer[26];
        Arrays.fill(frequency,0);
        for (char c : s.toCharArray()) {
            frequency[c - 'a']++;
        }
        Arrays.sort(frequency,Collections.reverseOrder());
        int count =0;
        int total = 0;
        for(int i=0;i<26;i++){
            if(frequency[i]>0){
                if(count<k){
                    count++;
                    total++;
                }else{
                    total += frequency[i];
                }
            }
        }
        return total - count;
    }
}