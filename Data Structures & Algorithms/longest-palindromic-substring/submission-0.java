class Solution {
    public String longestPalindrome(String s) {
        int count = 0;
        int temp = 0;
        int max = 0;
        String ret = "";
        int l = 0;
        int r = 0;
        for(int i= 0; i<s.length(); i++){
            //odd
            count = 1;
            l = i-1;
            r = i+1;
            while(l>=0 && r<s.length() && s.charAt(l)==(s.charAt(r))){
                count+=2;
                l--;
                r++;
            }
            if(count>max){
                max = count;
                ret = s.substring(l+1,r);
            }
            //even
            count = 0;
            l = i;
            r = i+1;
            while(r<s.length() && l>=0 && s.charAt(l)==(s.charAt(r))){
                count+=2;
                l--;
                r++;
            }
            if(count>max){
                max = count;
                ret = s.substring(l+1,r);
            }
        }
        return ret;
    }
}
