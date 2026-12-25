class Solution {
    public int secondHighest(String s) {
        List<Integer> arr = new ArrayList<>();
        int num = 0;
        int n = s.length();

        for(int i = 0; i<n; i++){
            char c = s.charAt(i);

            if(Character.isDigit(c)){
                num = num * 10 + (c -'0');
                
                if (!arr.contains(num)) {
                    arr.add(num);
                }
            }
            num = 0;
        }

        Collections.sort(arr, Collections.reverseOrder());

        if (arr.size() < 2) {
            return -1;
        }

        return arr.get(1);
    }
}