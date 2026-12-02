class Solution {
    public int[] twoSum(int[] numbers, int target) {
        

        int n = numbers.length;
        HashMap<Integer,Integer> map = new HashMap<>();

        for(int i=0;i<n;i++){
            map.put(numbers[i],i);
        }

        for(int i=0;i<n;i++){
            int complement = target-numbers[i];
            if(map.containsKey(complement)){
                return new int[]{i+1,map.get(complement)+1};
            }
        }
        return new int[]{};   
    }
}