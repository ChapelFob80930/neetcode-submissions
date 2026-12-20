class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        int[] seen = new int[nums.length];
        backtracking(nums, res, 0, new ArrayList<>(), seen);
        return res;
    }

    public void backtracking(int[] nums, List<List<Integer>> res, int l, ArrayList<Integer> path, int[] seen){
        if(l==nums.length){
            res.add(new ArrayList<>(path));
            return;
        }

        for(int i = 0; i<nums.length; i++){
            if(seen[i]!=1){
                path.add(nums[i]);
                seen[i] = 1;
                backtracking(nums, res, l+1, path, seen);
                path.remove(Integer.valueOf(nums[i]));
                seen[i] = 0;
            }
        }

    }
}