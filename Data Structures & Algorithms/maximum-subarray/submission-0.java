class Solution {
    public int maxSubArray(int[] nums) {
        int currSum = 0;
        int res = Integer.MIN_VALUE;

        for(int n: nums){
            currSum = Math.max(n, n+currSum);
            res = Math.max(res, currSum);
        }

        return res;
    }
}