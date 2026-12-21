class Solution {

    public List<String> res = new ArrayList<>();

    public List<String> generateParenthesis(int n) {
        backtracking(n, new StringBuilder(), 0, 0);
        return res;
    }

    public void backtracking(int n, StringBuilder path, int oc, int cc) {
        if(path.length() == 2 * n){
            res.add(path.toString());
        }

        if(oc<n){
            path.append("(");
            backtracking(n, path, oc+1, cc);
            path.deleteCharAt(path.length()-1);
        }

        if(cc<oc){
            path.append(")");
            backtracking(n, path, oc, cc+1);
            path.deleteCharAt(path.length()-1);     
        }
    }
}