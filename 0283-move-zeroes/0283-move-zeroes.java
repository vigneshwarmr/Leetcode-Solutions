class Solution {
    public void moveZeroes(int[] nums) {
        
        int n = nums.length;
        int left=0;

        for(int right =0;right<n;right++){
            if(nums[right]!=0){
                if(left!=right){
                    swap(nums,left,right);
                }
                left++;
            }
        }
    }

    private void swap(int[]nums,int left,int right){
        int temp = nums[left];
        nums[left]=nums[right];
        nums[right]=temp;
    }
}