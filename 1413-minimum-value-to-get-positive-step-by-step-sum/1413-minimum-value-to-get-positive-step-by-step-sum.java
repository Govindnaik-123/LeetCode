class Solution {
    public int minStartValue(int[] nums) {
        int min=0;
        int psum=0;
        for(int i:nums){
            psum=psum+i;
            min=Math.min(min,psum);
        }
        return 1-min;
    }
}