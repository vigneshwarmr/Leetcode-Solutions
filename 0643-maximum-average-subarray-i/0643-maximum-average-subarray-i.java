class Solution {
    public double findMaxAverage(int[] nums, int k) {
        
        int n = nums.length;
        long windowSum=0;

        for(int i=0;i<k;i++){
            windowSum+=nums[i];
        }

        long maxSum= windowSum;

        for(int i=k;i<n;i++){
            windowSum+= nums[i]-nums[i-k];

            if(windowSum>maxSum){
                maxSum=windowSum;
            }
        }
        return (double)maxSum/k;
    }
}