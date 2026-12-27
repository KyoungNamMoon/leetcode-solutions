class Solution {
    public String decodeString(String s) {
        Stack<Integer> num = new Stack<>();
        StringBuilder sb = new StringBuilder();
        Stack<String> str = new Stack<>();
        int index = 0;
        int current = 0;
        while(index < s.length()) {
            char c = s.charAt(index);
            if (Character.isDigit(c)) {
                current = current * 10 + (c - '0');
            } else if (c == '[') {
                num.push(current);
                str.push(sb.toString());
                current = 0;
                sb = new StringBuilder();
            } else if (c == ']') {
               String inner = sb.toString().repeat(num.pop());
               String newStr = str.pop() + inner;
               sb = new StringBuilder(newStr);
            } else {
                sb.append(c);
            }
            index++;
          
        }
        return sb.toString();
    }
}