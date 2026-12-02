class Solution {
    public int maxArea(int[] height) {
        int max=0;
        int left=0;
        int right = height.length-1;
        

        for(int i=0;i<height.length-1;i++){
            int h = Math.min(height[left],height[right]);
            int width = right-left;
            
            max= Math.max(max,width*h);

            if(height[left]<height[right]){
                left++;
            }else{
                right--;
            }
        }
        return max;
    }
}