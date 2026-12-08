class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long totalSum = 0;
        for(int num: nums){
            totalSum += num;
        }
        long leftSum = 0;
        long minDiff =Long.MAX_VALUE;
        int resultIndex = 0;
        for(int i=0;i<n;i++){
            leftSum += nums[i];
            long leftAvg = leftSum /(i+1);
            int rightCount = n - i - 1;
            long rightAvg = (rightCount==0) ? 0 : (totalSum- leftSum)/ rightCount;
            long diff = Math.abs(leftAvg - rightAvg);
            if(diff<minDiff){
                minDiff = diff;
                resultIndex = i;
            }
        }
        return resultIndex;
    }
}