class Solution {
    public List<Integer> findValidElements(int[] nums) {
        ArrayList<Integer>res=new ArrayList<>();
        for(int i=0;i<nums.length;i++){
            int max1=-1;
            int max2=-1;
            int left=0;
            int right=nums.length-1;
           while(left<i){
            max1=Math.max(max1,nums[left]);
            left++;
           }
            while(right>i){
            max2=Math.max(max2,nums[right]);
            right--;
           }
           if(nums[i]>max1 || nums[i]>max2){
            res.add(nums[i]);
           }
        }
        return res;
    }
}