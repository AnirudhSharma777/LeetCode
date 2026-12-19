class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> ans = new ArrayList<>();
        
        for (String str : strs) {
            boolean isGrouped = false;

            for (List<String> group : ans) {
                if (isGrouped(str, group.get(0))) {
                    group.add(str);
                    isGrouped = true;
                    break;
                }
            }

            if (!isGrouped) {
                List<String> newGroup = new ArrayList<>();
                newGroup.add(str);
                ans.add(newGroup);
            }
        }

        return ans;
    }

    private boolean isGrouped(String s,String s1){

        if(s.length() != s1.length()){
            return false;
        }
        
        int[] freq = new int[26];

        for(char c : s.toCharArray()){
            freq[c-'a']++;
        }

        for(char ch : s1.toCharArray()){
            freq[ch-'a']--;
        }

        for(int i : freq){
            if(i != 0){
                return false;
            }
        }

        return true;        
    }
}