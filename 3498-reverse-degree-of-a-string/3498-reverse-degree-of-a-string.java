class Solution {
    public int reverseDegree(String s) {
        int n = s.length();
        int ans = 0;
        for(int i = 0; i<n; i++){
            int num = 26 - (s.charAt(i) - 'a');
            int product = num * (i+1);
            ans += product;
        }
        return ans;
    }
}