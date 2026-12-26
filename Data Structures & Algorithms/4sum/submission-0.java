class Solution {

    List<List<Integer>> res = new ArrayList<>();
    List<Integer> quad = new ArrayList<>();

    public List<List<Integer>> fourSum(int[] nums, int target) {
        Arrays.sort(nums);
        ksum(nums, 4, 0, target);
        return res;
    }

    public void ksum(int[] nums, int k, int start, long target){
        if(k==2){
            int l = start;
            int r = nums.length-1;
            while(l<r){

                long total = nums[l]+nums[r];

                if(total<target){
                    l++;
                }

                else if(total>target){
                    r--;
                }

                else{
                    res.add(new ArrayList<>(quad));
                    res.get(res.size()-1).add(nums[l]);
                    res.get(res.size()-1).add(nums[r]);
                    l++;
                    r--;

                    while(l<r && nums[l] == nums[l-1]){
                        l++;
                    }

                    while(l<r && nums[r] == nums[r+1]){
                        r--;
                    }
                }
            }

            return;
        }

        for(int i = start; i<nums.length-k+1; i++){
            if(i>start && nums[i] == nums[i-1]){
                continue;
            }
            quad.add(nums[i]);
            ksum(nums, k-1, i+1, target - nums[i]);
            quad.remove(quad.size()-1);
        }
    }
}