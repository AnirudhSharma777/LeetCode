class Solution {
    public int strStr(String haystack, String needle) {
        if(haystack.length() == 0 || needle.length() == 0){
            return 0;
        }

        int n = haystack.length();
        int m = needle.length();

        int[] lps = compareLPS(needle);

        int i = 0;
        int j = 0;

        while(i < n){
            if(haystack.charAt(i) == needle.charAt(j)){
                i++;
                j++;
                if(j == m){
                    return i - j;
                }
            }
            else{
                if(j != 0){
                    j = lps[j-1];
                }
                else{
                    i++;
                }
            }
        }

        return -1;
    }

    private int[] compareLPS(String needle){
        int n = needle.length();

        int[] lps = new int[n];

        int len = 0;
        int i = 1;

        while(i < n){
            if(needle.charAt(i) == needle.charAt(len)){
                len++;
                lps[i] = len;
                i++;
            }
            else{
                if(len != 0){
                    len = lps[len-1];
                }else{
                    lps[i] = 0;
                    i++;
                }
            }
        }

        return lps;
    }
    
}