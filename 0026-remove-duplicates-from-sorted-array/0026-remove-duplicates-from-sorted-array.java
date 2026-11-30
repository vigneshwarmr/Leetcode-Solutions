class Solution {
    public int removeDuplicates(int[] nums) {
       
        int n = nums.length;
        if(n==0)return 0;

        int unq =1;
       
        for(int i=1;i<n;i++){
            if(nums[i]!=nums[i-1]){
                nums[unq]=nums[i];
                unq++;
            }
        }
        return unq;
    }
}