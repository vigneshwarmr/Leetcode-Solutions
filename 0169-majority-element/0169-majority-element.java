class Solution {
    public int majorityElement(int[] nums) {
        
        int n= nums.length;
        HashMap<Integer,Integer> map= new HashMap<>();
        int threshold = n/2;

        for(int i=0;i<n;i++){
            int count= map.getOrDefault(nums[i],0)+1;

            if(count>threshold)return nums[i];

            map.put(nums[i],count);
        }

        return -1;
    }
}