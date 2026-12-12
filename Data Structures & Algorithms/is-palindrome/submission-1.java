class Solution {
    public boolean isPalindrome(String s) {
        int i = 0;
        int j = s.length()-1;
        String t = s.toLowerCase();
        while(i<=j){
            if(!Character.isLetterOrDigit(t.charAt(i))){
                i++;
            }else if(!Character.isLetterOrDigit(t.charAt(j))){
                j--;
            }else{
                if(t.charAt(i)!=t.charAt(j)){
                    return false;
                }
                i++;
                j--;
            }
        }
        return true;
    }
}
