class Solution {
    public long maxProduct(int[] nums) {
        long max1=-1;
        long max2=-1;
        int indx1=-1;
        int indx2=-1;
        for(int i=0;i<nums.length;i++){
            long chakri=Math.abs((long)nums[i]);
            if(max1<chakri){
                max1=chakri;
                indx1=i;
            }
        }
        for(int i=0;i<nums.length;i++){
            if(i==indx1){
                continue;
            }
             long chakri=Math.abs((long)nums[i]);
            if(max2<chakri){
                max2=Math.abs(nums[i]);
                indx2=i;
            }
        }
        
        if((nums[indx1]>0 && nums[indx2]>0) || (nums[indx1]<0 && nums[indx2]<0) ){
            return nums[indx1]*(long)nums[indx2]*(100000L);
        }
         return nums[indx1]*(long)nums[indx2]*(-100000L);
    }
}