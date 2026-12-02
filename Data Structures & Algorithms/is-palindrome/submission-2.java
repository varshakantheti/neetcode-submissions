class Solution {
    public boolean isPalindrome(String s) {
        int r = s.length()-1;
        int l = 0;
        while(l<r){
            if(!Character.isLetterOrDigit(s.charAt(l))){
                l++;
            } else if (!Character.isLetterOrDigit(s.charAt(r))){
                r--;
            } else{
                if(Character.toLowerCase(s.charAt(l))!=Character.toLowerCase(s.charAt(r))){
                    return false;
                }
                r--;
                l++;
            }
        }
        return true;
    }
    
}
