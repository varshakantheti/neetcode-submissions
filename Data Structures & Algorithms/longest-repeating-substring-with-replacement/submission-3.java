class Solution {
    public int characterReplacement(String s, int k) {
        HashMap<Character, Integer> map = new HashMap<>();
        int ret = 1;
        int l = 0;
        for(int r= 0; r<s.length();r++){
            map.put(s.charAt(r), map.getOrDefault(s.charAt(r),0)+1);
            int max = isValid(map);
            while(r-l+1-max>k ){
                map.put(s.charAt(l),map.get(s.charAt(l))-1);
                l++;
                max = isValid(map);
            }
            ret = Math.max(r-l+1, ret);
        }
        return ret;
    }
    public int isValid(HashMap<Character, Integer> map){
        int max = 0;
        for(int val : map.values()){
            max = Math.max(max, val);
        }
        return max;
    }
}
// 5
//3
//1
