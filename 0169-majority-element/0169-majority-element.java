class Solution {
    public int majorityElement(int[] nums) {
        
        int people =0;
        int count=0;

        for(int num:nums){
            if(count==0){
                people=num;
            }
            
            if(num==people){
                count++;
            }else{
                count--;
            }
        }
        return people;
    }
}