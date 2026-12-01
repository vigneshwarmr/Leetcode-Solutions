class Solution {
    public int longestConsecutive(int[] nums) {
        
        int n  = nums.length;
        
        if(n==0)return 0;

        HashSet<Integer> set = new HashSet<>();

        for(int num:nums){
            set.add(num);
        }
        int max=Integer.MIN_VALUE;

        for(int num:set){
            if(!set.contains(num-1)){
                int currentElem=num;
                int Streak =1;
            

            while(set.contains(currentElem+1)){
                Streak++;
                currentElem++;
            }
             max=Math.max(max,Streak);
        }
        
    }
    return max;
    }
}