class Solution {
    String[] mapped = {"","","abc","def","ghi","jkl","mno", "pqrs","tuv","wxyz"};
    public List<String> letterCombinations(String digits) {
        List<String> ret = new ArrayList<>();
        if(digits.equals("")){
            return ret;
        }
        backtrack(digits, 0, new StringBuilder(), ret);
        return ret;
    }
    public void backtrack(String digits, int index, StringBuilder current, List<String> ret){
        if(index==digits.length()){
            ret.add(current.toString());
            return;
        }
        for(char c : mapped[digits.charAt(index) - '0'].toCharArray()){
            current.append(c);
            backtrack(digits, index+1, current, ret);
            current.deleteCharAt(index);
        }
    }
}
