class Solution {
    public boolean checkString(String s) {
        int n = s.length();
        int max = -1;
        int min = n;
        for(int i=0;i<n;i++){
            if(s.charAt(i) == 'a'){
                if(max<i){
                    max = i;
                }
            }
            if(s.charAt(i) == 'b'){
                if(min ==n){
                min = i;
                }
            }
        } 
        return max < min;
    }
}