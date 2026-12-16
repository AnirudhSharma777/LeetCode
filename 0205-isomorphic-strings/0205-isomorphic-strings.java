class Solution {
    public boolean isIsomorphic(String s, String t) {
        
        if(s.length() != t.length()){
            return false;
        }

        HashMap<Character, Character> hms = new HashMap<>();
        HashMap<Character, Character> hmt = new HashMap<>();

        for(int i = 0; i<s.length(); i++){
            char ch1 = s.charAt(i);
            char ch2 = t.charAt(i);

            if(!hms.containsKey(ch1)){
                hms.put(ch1,ch2);
            }else if(hms.get(ch1) != ch2){
                return false;
            }


            if(!hmt.containsKey(ch2)){
                hmt.put(ch2,ch1);
            }else if(hmt.get(ch2) != ch1){
                return false;
            }

        }

        return true;
    }
}