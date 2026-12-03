class Solution {
    public double findMaxAverage(int[] nums, int k) {
        
        int n = nums.length;
        long WindowSum=0;

        for(int i=0;i<k;i++){
            WindowSum+= nums[i];
        }

        long maxAvg=WindowSum;

        for(int i=k;i<n;i++){
            WindowSum += nums[i]-nums[i-k];

            if(WindowSum>maxAvg){
                maxAvg=WindowSum;
            }
        }

        return (double)maxAvg/k;
    }
}