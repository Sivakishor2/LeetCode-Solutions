class Solution {
    public String largestEven(String s) {
        int l = s.length();
        for(int i=l-1;i>=0;i--){
            if(s.charAt(i) != '2'){
                s = s.substring(0,i);
            }
            else{
                break;
            }
        }
        return s;
    }
}