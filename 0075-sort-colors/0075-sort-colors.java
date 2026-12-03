class Solution {
    public void sortColors(int[] nums) {
        
        int n = nums.length;

        for(int i=0;i<n-1;i++){
            boolean swapped=false;

            for(int j=0;j<n-1-i;j++){
        
                if(nums[j]>nums[j+1]){
                    sort(nums,j,j+1);
                    swapped=true;
                }
            }
            if(!swapped)break;
        }
        return;
    }
    private void sort(int[]nums,int left,int right){
        
            int temp = nums[left];
            nums[left]=nums[right];
            nums[right]=temp;
            left++;
            right--;
        
    }
}