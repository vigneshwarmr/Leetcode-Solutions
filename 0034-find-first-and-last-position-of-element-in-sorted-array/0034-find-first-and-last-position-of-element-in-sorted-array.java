class Solution {
    public int[] searchRange(int[] nums, int target) {
        if(nums.length==0)return new int[]{-1,-1};
        return new int[]{lowerBound(nums,target),upperBound(nums,target)};

    }

    private int lowerBound(int[]nums,int target){
        int low =0;
        int high= nums.length-1;
        int ans=-1;

        while(low<=high){
            int mid= low+(high-low)/2;

            if(nums[mid]==target){
                ans=mid;
                high=mid-1;
            }else if(nums[mid]<target){
                low=mid+1;
            }else{
                high=mid-1;
            }
        }
        return ans;
    }


    private int upperBound(int[]nums,int target){
        int low =0;
        int high= nums.length-1;
        int ans=-1;

        while(low<=high){
            int mid= low+(high-low)/2;

            if(nums[mid]==target){
                ans=mid;
                low=mid+1;
            }else if(nums[mid]<target){
                low=mid+1;
            }else{
                high=mid-1;
            }
        }
        return ans;
    }
}