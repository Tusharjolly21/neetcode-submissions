class Solution {
    public boolean isPalindrome(String s) {
        StringBuilder sbr = new StringBuilder();
        for(char c: s.toCharArray()){
            if(Character.isLetterOrDigit(c)){
                sbr.append(Character.toLowerCase(c));
            }
        }
        return sbr.toString().equals(sbr.reverse().toString());
    }
}
