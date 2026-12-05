class Solution {
    public int subarraysDivByK(int[] nums, int k) {
        
        int n =nums.length;
        HashMap<Integer,Integer> map = new HashMap<>();
        map.put(0,1);
        int count=0;
        int total=0;


        for(int num:nums){
            total+=num;
            int rem = total%k;
            if (rem < 0) {
                rem += k;
            }

            if(map.containsKey(rem)){
                count+=map.get(rem);
            }
            map.put(rem,map.getOrDefault(rem,0)+1);
        }

        return count;
    }
}