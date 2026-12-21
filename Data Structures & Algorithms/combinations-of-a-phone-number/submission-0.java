class Solution {

    private List<String> res = new ArrayList<>();
    private String[] digitToChar = {
        "", "", "abc", "def", "ghi", "jkl", "mno", "qprs", "tuv", "wxyz"
    };

    public List<String> letterCombinations(String digits) {
        if(digits.length()==0){
            return res;
        }

        backtracking(digits, "", 0);
        return res;
    }

    public void backtracking(String digits, String currStr, int i){
        if(currStr.length()==digits.length()){
            res.add(currStr);
            return;
        }

        String possChars = digitToChar[digits.charAt(i)-'0'];
        for(char c:possChars.toCharArray()){
            backtracking(digits, currStr+c, i+1);
        }
    }
}