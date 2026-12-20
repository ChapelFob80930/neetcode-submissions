class Solution {
    List<List<Integer>> res = new ArrayList<>();
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        backtracking(nums, 0, new ArrayList<>());
        return res;   
    }

    public void backtracking(int[] nums, int start, ArrayList<Integer> path){

        res.add(new ArrayList<>(path));

        if(start == nums.length){
            return;
        }

        for(int i = start; i<nums.length; i++){

            if(i>start && nums[i]==nums[i-1]){
                continue;
            }

            path.add(nums[i]);
            backtracking(nums, i+1, path);
            path.remove(Integer.valueOf(nums[i]));
        }
    }   
}