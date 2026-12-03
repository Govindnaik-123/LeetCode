class Solution {
    public int sumOfGoodNumbers(int[] nums, int k) {
        int sum=0;
        for(int i=0;i<nums.length;i++){
            if(i+k<=nums.length-1 && i+k>=0 && i-k<=nums.length-1 && i-k>=0){
                if(nums[i]>nums[i-k] && nums[i]>nums[i+k]){
                    sum=sum+nums[i];
                }
            }
            else if(i-k<0 ){
                if(nums[i]>nums[i+k])
                    sum=sum+nums[i];
                }
            else if(i+k>nums.length-1){
                if(nums[i]>nums[i-k])
                sum=sum+nums[i];
            }

        }
        return sum;
    }
}