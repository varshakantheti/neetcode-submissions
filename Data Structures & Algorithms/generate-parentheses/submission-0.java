class Solution {
    List<String> ret = new ArrayList<>();
    public List<String> generateParenthesis(int n) {
        StringBuilder temp = new StringBuilder("(");
        backtrack(n, temp, 1,0);
        return ret;
    }
    public void backtrack(int n, StringBuilder temp, int open, int closed){
        if(temp.length()==(n*2)){
            ret.add(temp.toString());
            return;
        }
        if(open<n){
            temp.append("(");
            backtrack(n, temp, open+1, closed);
            temp.deleteCharAt(temp.length()-1);
        }
        if(closed<open){
            temp.append(")");
            backtrack(n, temp, open, closed+1);
            temp.deleteCharAt(temp.length()-1);
        }
    }
}
