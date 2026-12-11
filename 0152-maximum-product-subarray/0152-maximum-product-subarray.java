class Solution {
    public int maxProduct(int[] nums) {
        
        int res = nums[0];
        int currMax=nums[0];
        int currMin =nums[0];

        for(int i=1;i<nums.length;i++){
            int prevMax= currMax;

            currMax= Math.max(nums[i],Math.max(prevMax*nums[i],currMin *nums[i]));

            currMin= Math.min(nums[i],Math.min(prevMax*nums[i],currMin*nums[i]));
            res=Math.max(res,currMax);

        }
        return res;
    }
}