class Solution {
    public int maxProduct(int[] nums) {
        
        int res=nums[0];
        int CurrMax=nums[0];
        int CurrMin=nums[0];


        for(int i=1;i<nums.length;i++){
            int prevMax= CurrMax;
            CurrMax=Math.max(nums[i],Math.max(prevMax*nums[i],CurrMin*nums[i]));
            CurrMin= Math.min(nums[i],Math.min(prevMax*nums[i],CurrMin*nums[i]));
            res=Math.max(res,CurrMax);
    }
        return res;
    }
}