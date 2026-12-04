class Solution {
    public boolean backspaceCompare(String s, String t) {
        return backspaceString(s).equals(backspaceString(t));
    }

    private String backspaceString(String s) {
        StringBuilder backspaceStringBuilder = new StringBuilder();
        for(int i=0; i<s.length(); i++) {
            if(s.charAt(i)=='#') {
                if(backspaceStringBuilder.length()>0) {
                    backspaceStringBuilder.setLength(backspaceStringBuilder.length()-1);
                }
            } else {
                backspaceStringBuilder.append(s.charAt(i));
            }
        }
        return backspaceStringBuilder.toString();
    }
}
