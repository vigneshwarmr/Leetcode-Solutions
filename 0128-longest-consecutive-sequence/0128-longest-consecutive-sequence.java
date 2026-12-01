class Solution {
    public int longestConsecutive(int[] nums) {
        
   
        int n = nums.length;
        if(n==0)return 0;
        int max=Integer.MIN_VALUE;

        HashSet<Integer> set = new HashSet<>();

        for(int num:nums){
            set.add(num);
        }

        for(int num:set){
            if(!set.contains(num-1)){
                int currentElement=num;
                int Streak=1;


                while(set.contains(currentElement+1)){
                    currentElement++;
                    Streak++;
                }
                max= Math.max(max,Streak);
            }
        }
        return max;
    }
}