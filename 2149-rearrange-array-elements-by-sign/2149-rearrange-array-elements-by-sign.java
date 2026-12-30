class Solution {
    public int[] rearrangeArray(int[] nums) {
        int a[]=new int[nums.length];
        int i=0;
        int j=0;
        int k=0;
        while(i<nums.length){
            if(nums[i]>0){
                a[k++]=nums[i];
            }
            i++;
        }
        while(j<nums.length){
            if(nums[j]<0){
                a[k++]=nums[j];
            }
            j++;
        }
        int res[]=new int[nums.length];
        int m=0;
        int n=nums.length/2;
        for(int l=0;l<nums.length;l++){
            if(l%2==0){
                res[l]=a[m];
                m++;
            }else{
                res[l]=a[n];
                n++;
            }
        }
        return res;
    }
}