class Solution {
    public String decodeString(String s) {
        int n = s.length();
        Stack<Integer> countSt = new Stack<>();
        Stack<StringBuilder> stringSt = new Stack<>();

        StringBuilder current = new StringBuilder();
        int num = 0;

        for(int i = 0; i<n; i++){
            char ch = s.charAt(i);

            if(Character.isDigit(ch)){
                num = num * 10 + (ch - '0');
            }
            else if(ch == '['){
                countSt.push(num);
                stringSt.push(current);
                current = new StringBuilder();
                num = 0;
            }
            else if(ch == ']'){
                StringBuilder previous = stringSt.pop();
                int count = countSt.pop();
                for(int j = 0; j<count; j++){
                   previous.append(current);
                }

                current = previous;
            }
            else{
                current.append(ch);
            }
        }

        return current.toString();
    }
}