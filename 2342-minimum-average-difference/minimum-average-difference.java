class Solution {
    public int minimumAverageDifference(int[] nums) {
        long totalSum = 0;
        int n = nums.length;
        
        for(int num : nums){
            totalSum += num;
        }

        long minDiff = Long.MAX_VALUE;
        long leftSum = 0;
        int ans = 0;

        for(int i = 0; i < n; i++){
            leftSum += nums[i];
            long rightSum = totalSum - leftSum;
            
            long leftAvg = leftSum / (i + 1);

            long rightAvg = 0;
            if(i != n - 1){
                rightAvg = rightSum / (n - i - 1);
            }

            long diff = Math.abs(leftAvg - rightAvg); 
            if(diff < minDiff){
                minDiff = diff;
                ans = i;
            }
        }
        return ans;
    }
}