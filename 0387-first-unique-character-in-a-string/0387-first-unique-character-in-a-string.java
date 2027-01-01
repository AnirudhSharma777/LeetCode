class Solution {
    public int firstUniqChar(String s) {
        HashMap<Character,Integer> hm = new HashMap<>();
        for(char ch : s.toCharArray()){
            hm.put(ch,hm.getOrDefault(ch,0)+1);
        }

        for(int i = 0; i<s.length(); i++){
            char c = s.charAt(i);
            if(hm.get(c) == 1){
                return i;
            }
        }

        return -1;
    }
}