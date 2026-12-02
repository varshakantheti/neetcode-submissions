class Solution {
    public int strStr(String haystack, String needle) {
        int start = 0;
        int r = 0;
        while(r<=haystack.length()-needle.length()){
            for(char c : needle.toCharArray()){
                if(haystack.charAt(r)!=c){
                    start += 1;
                    r = start;
                    break;
                } else {
                    if(r-start==needle.length()-1){
                        return start;
                    }
                    r++;
                }
            }

        }
        return -1;
        
    }
}