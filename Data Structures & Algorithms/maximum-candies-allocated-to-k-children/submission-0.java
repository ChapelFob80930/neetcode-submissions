class Solution {
    public int maximumCandies(int[] candies, long k) {
        long total = 0;
        int maxPile = 0;

        for(int c: candies){
            total+=c;
            maxPile = Math.max(maxPile, c);
        }

        if(total<k){
            return 0;
        }

        int l = 0;
        int r = (int) Math.min(maxPile, total/k);

        while(l<r){
            int mid = l + (r-l+1) / 2;

            long numberOfPortions = 0;

            for(int c:candies){
                numberOfPortions += c/mid;

                if(numberOfPortions >= k){
                    break;
                }
            }

            if(numberOfPortions>=k){
                l = mid;
            }
            else{
                r = mid - 1;
            }
        }

        return l;
    }
}