class Solution {
    public void nextPermutation(int[] nums) {
        int idx=-1;
        int  n=nums.length;
        //find the pivote element index
        for(int i=n-2;i>=0;i--){
            if(nums[i]<nums[i+1]){
                idx=i;
                break;
            }
        }
        //No such element just reverse the given array
        if(idx==-1){
            int i=0;
            int j=n-1;

            while(i<j){
                int temp=nums[i];
                nums[i]=nums[j];
                nums[j]=temp;
                i++;
                j--;
            }

        }
        else{
            /*if you find the pivote element Index then
             Swap(nums[idx],nextGreater element with the nums[idx])*/
            for(int i=n-1;i>idx;i--){
                if(nums[i]>nums[idx]){ //condition to find the next GreaterElement
                    int temp=nums[idx];
                    nums[idx]=nums[i];
                    nums[i]=temp;
                    break;
                }
            }
            //final Step to reverse the nums from "nums[idx+1] to nums[n-1]""
            int i=idx+1;
            int j=n-1;
            while(i<j){
                int temp=nums[i];
                nums[i]=nums[j];
                nums[j]=temp;
                i++;
                j--;
            }
        }
    }
}