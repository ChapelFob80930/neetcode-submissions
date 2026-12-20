class Solution {

    List<List<Integer>> res = new ArrayList<>();

    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        Arrays.sort(candidates);
        backtracking(candidates, target, new ArrayList<>(), 0);
        return res;
    }

    public void backtracking(int[] candidates, int target, ArrayList<Integer> path, int start){

        if(target == 0){
            res.add(new ArrayList<>(path));
            return;
        }

        for(int i = start; i<candidates.length; i++){

            if(target - candidates[i]<0){
                return;
            }

            path.add(candidates[i]);

            backtracking(candidates, target-candidates[i], path, i);

            path.remove(Integer.valueOf(candidates[i]));
        }
    }
}