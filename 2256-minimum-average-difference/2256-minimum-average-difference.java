class Solution {
    public int minimumAverageDifference(int[] nums) {
        long min=Integer.MAX_VALUE;
        int n=nums.length;
        int res=0;
        int c1=0;
        long psum=0;
        long sum=0;
        for(int i:nums){
            sum=sum+i;
        }
        for(int i=0;i<nums.length;i++){
            c1++;
            psum=(psum+nums[i]);
            sum=sum-nums[i];
            long a=(psum/(int)(i+1));
            long b=(n-c1==0)?0:(sum/(int)(n-c1));
            long temp=Math.abs(a-b);
            if(temp<min){
                min=temp;
                res=i;
            }
            
        }
        return res;
      
    }
}