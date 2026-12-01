class Solution {
    public List<Integer> majorityElement(int[] nums) {
        
        int count1=0;
        int count2=0;
        int Element1=0;
        int Element2=0;

        for(int i=0;i<nums.length;i++){
            if(count1==0 && nums[i]!=Element2){
                Element1=nums[i];
                count1=1;
            }else if(count2==0 && nums[i]!=Element1){
                Element2=nums[i];
                count2=1;
            }else if(nums[i]==Element1){
                count1++;
            }else if (nums[i]==Element2){
                count2++;
            }else{
                count1--;
                count2--;
            }
        }

        count1=0;
        count2=0;
        int threshold = nums.length/3;
        List<Integer> result = new ArrayList<>();

        for(int num:nums){
            if(num==Element1)count1++;
            if(num==Element2)count2++;
        }

        if(count1>threshold)result.add(Element1);
        if(count2>threshold && Element1!=Element2 )result.add(Element2);

        return result;
    }
}