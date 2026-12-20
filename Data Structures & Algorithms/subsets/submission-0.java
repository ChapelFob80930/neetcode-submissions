class Solution {

    List<List<Integer>> res = new ArrayList<>();

    public List<List<Integer>> subsets(int[] nums) {
        backtracking(nums, 0, new ArrayList<>());
        return res;
    }

    public void backtracking(int[] nums, int start, List<Integer> path){
        
        res.add(new ArrayList<>(path));
        
        
        for(int i = start; i<nums.length; i++){
            path.add(nums[i]);

            backtracking(nums, i+1, path);

            path.remove(Integer.valueOf(nums[i]));
        }
    }
}