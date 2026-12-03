class Solution {
    List<String> ret = new ArrayList<>();
    String[] store = {"","","abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"};
    public List<String> letterCombinations(String digits) {
        if(digits.length()==0){
            return ret;
        }
        StringBuilder sb = new StringBuilder();
        backtrack(digits, sb, 0 );
        return ret;
    }
    public void backtrack(String digits, StringBuilder cur, int index){
        if(cur.length()==digits.length()){
            ret.add(cur.toString());
            return;
        }
        for(int i = 0; i<store[digits.charAt(index)-'0'].length(); i++){
            cur.append(store[digits.charAt(index)-'0'].charAt(i));
            backtrack(digits,cur, index+1);
            cur.deleteCharAt(index);
        }
    }
}
