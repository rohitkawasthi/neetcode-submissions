class Solution {

    private record Pair(StringBuilder sb, int count){}

    public String decodeString(String s) {
        Deque<Pair> stack = new ArrayDeque<>();
        stack.push(new Pair(new StringBuilder(""), 1));
        
        for(int i=0; i<s.length(); i++) {
            char ch = s.charAt(i);

            int start = i;
            while(Character.isDigit(ch)) {
                ch = s.charAt(++i);
            }
            int count = (start<i) ? Integer.parseInt(s.substring(start, i)) : 0;

            if(count!=0) {
                stack.push(new Pair(new StringBuilder(""), count));
                continue;
            }

            if(ch == ']' && stack.size()>1) {
                Pair pair = stack.pop();
                Pair currTop = stack.peek();
                String temp = pair.sb.toString();
                for(int j=1; j<=pair.count; j++) {
                    currTop.sb.append(temp);
                }
            } else
                if(Character.isLowerCase(ch)) {
                    Pair currTop = stack.peek();
                    currTop.sb.append(ch);
                }
        }
        return stack.peek().sb.toString();
    }
}