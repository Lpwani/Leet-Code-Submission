class Solution {
    public int minimumAverageDifference(int[] nums) {
        
        int n = nums.length;
        long prefixSum[] = new long[n];
        long suffixSum[] = new long[n];

        long currPref = 0;
        long currSuff = 0;

        for(int i = 0; i < n; i++){
            prefixSum[i] += (currPref + nums[i]);
            prefixSum[i] /= (i+1);
            currPref += nums[i];
        }

        for(int i = n-1; i >= 0; i--){
            suffixSum[i] += (currSuff + nums[i]);
            suffixSum[i] /= (n-i);
            currSuff += nums[i];
        }

        long maxAvgDiff = Integer.MAX_VALUE;
        int ansIdx = -1;

        for(int i = 0; i < n; i++){
            long currPrefVal = prefixSum[i];
            long currSuffVal = (i+1 < n) ? suffixSum[i+1] : 0;

            if(maxAvgDiff > Math.abs(currPrefVal - currSuffVal)){
                maxAvgDiff = Math.abs(currPrefVal - currSuffVal);
                ansIdx = i;
            }
        }

        return ansIdx;

    }
}