class Solution {
    public int maxProduct(int[] nums) {
        int res = nums[0];
        int currMax = 1;
        int currMin = 1;

        for(int n : nums){
            int tmp = n * currMax;
            currMax = Math.max(n, Math.max(n*currMax, n*currMin));
            currMin = Math.min(n, Math.min(tmp, n*currMin));
            res = Math.max(res, currMax);
        }

        return res;
    }
}