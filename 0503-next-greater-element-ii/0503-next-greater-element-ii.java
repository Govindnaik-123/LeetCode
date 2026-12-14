class Solution {
    public int[] nextGreaterElements(int[] nums) {
       int res[]=new int[nums.length];
       for(int i=0;i<nums.length;i++){
        res[i]=-1;
       }
       for(int i=0;i<nums.length;i++){
        int j=i;
        boolean chakri=false;
        while(j<nums.length){
            if(nums[i]<nums[j]){
                res[i]=nums[j];
                break;
            }
            if(j==nums.length-1 && !chakri){
                j=-1;
                chakri=true;
            }
            if(j==nums.length-1 && chakri){
                break;
            }
            j++;
        }
       }
       return res; 
    }
}