class Solution {
    public int removeDuplicates(int[] nums) {
        
        int n = nums.length;

        if(nums.length ==0)return 0;

        int unique =1;

        for(int i=1;i<n;i++){
            if(nums[i]!=nums[i-1]){
                nums[unique]=nums[i];
                unique++;
            }
        }

        return unique;
    }
}