class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        
        int left =0;
        int minLen= Integer.MAX_VALUE;
        int currentSum=0;

        for(int right=0;right<nums.length;right++){
            currentSum+=nums[right];

            while(currentSum>=target){
                minLen = Math.min(minLen,right-left+1);
                currentSum-=nums[left];
                left++;
            }
        }
        

        if(minLen==Integer.MAX_VALUE)minLen=0;
        return minLen;

    }
}