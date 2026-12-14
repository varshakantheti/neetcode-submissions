class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        boolean[] store = new boolean[s.length()+1];
        Arrays.fill(store, false);
        store[0] = true;
        for(int c = 0; c<s.length();c++){
            for(int i=0; i<=c; i++){
                if(wordDict.contains(s.substring(i,c+1)) && store[i]==true){
                    store[c+1] = true;
                }
            }
        }
        return store[s.length()];
    }
}
