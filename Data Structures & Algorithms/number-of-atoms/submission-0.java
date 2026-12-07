class Solution {
    /*
        Ca(O2N(OOaH)2)5
    */

    private record Pair(String symbol, int level){}

    public String countOfAtoms(String formula) {
        Deque<Integer> countStack = new ArrayDeque<>();
        countStack.push(1);
        Map<String, Integer> elementCountMap = new HashMap<>();
        
        for(int i=formula.length()-1; i>=0; i--) {
            char ch = formula.charAt(i);
            int count = 1;
            if(Character.isDigit(ch)) {
                int j=0;
                count = 0;
                while(Character.isDigit(ch)) {
                    count += (ch-48)*((int)Math.pow(10,j++));
                    ch = formula.charAt(--i);
                }
            }
            String element = "";
            if(Character.isUpperCase(ch)) {
                element = String.valueOf(ch);
            } else
                if(Character.isLowerCase(ch)) {
                    int end = i+1;
                    while(Character.isLowerCase(ch)) {
                        ch = formula.charAt(--i);
                    }
                    element = formula.substring(i, end);
                }
            if(element.length() != 0) {
                elementCountMap.put(element, elementCountMap.getOrDefault(element, 0)+(count*countStack.peek()));
            } else
                if(ch == ')') {
                    countStack.push(count*countStack.peek());
                } else
                    if(ch == '(') {
                        countStack.pop();
                    }
        }
        
        Map<String, Integer> elementCountTreeMap = new TreeMap<>(elementCountMap);
        StringBuilder resultSb = new StringBuilder();
        for(Map.Entry<String,Integer> elementCount : elementCountTreeMap.entrySet()) {
            resultSb.append(elementCount.getKey()+(elementCount.getValue() == 1 ? "" : elementCount.getValue()));
        }
        return resultSb.toString();
    }
}
