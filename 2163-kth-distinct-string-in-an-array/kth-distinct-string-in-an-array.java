class Solution {
    public String kthDistinct(String[] arr, int k) {
        int l = arr.length;
        HashMap<String, Integer> mp = new HashMap<>();
        for (int i=0;i<l;i++) {
            String s = arr[i];
            if (mp.containsKey(s)) {
                mp.put(s, mp.get(s) + 1);
            } else {
                mp.put(s, 1);
            }
        }
        for (int i=0;i<l;i++) {
            String s = arr[i];
            if (mp.get(s) == 1) {
                k--;
                if (k==0) {
                    return s; 
                }
            }
        }
        return "";
    }
}