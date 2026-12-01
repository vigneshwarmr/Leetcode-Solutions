class Solution {
    public int majorityElement(int[] nums) {
        
        HashMap <Integer,Integer> map = new HashMap<>();

        int threshold = nums.length/2;

        for(int i=0;i<nums.length;i++){
            int count = map.getOrDefault(nums[i],0)+1;

            if(count>threshold)return nums[i];
            map.put(nums[i],count);
        }

        return -1;
    }
}