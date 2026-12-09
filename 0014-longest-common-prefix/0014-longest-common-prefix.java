class Solution {
    public String longestCommonPrefix(String[] strs) {

        if(strs.length == 0 || strs == null){
            return "";
        }
        int n = strs.length;
        Arrays.sort(strs);
        String first = strs[0];
        String last = strs[n-1];

        int i = 0;
        while(i<first.length()){
            if(first.charAt(i) != last.charAt(i)){
                return first.substring(0,i);
            }
            i++;
        }
        
        return first;
    }
}