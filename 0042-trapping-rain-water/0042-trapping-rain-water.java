class Solution {
    public int trap(int[] height) {
        int pre[]=new int[height.length];
        int suf[]=new int[height.length];
        int n=height.length;
        int max1=height[0];
        for(int i=0;i<n;i++){
            max1=Math.max(max1,height[i]);
            pre[i]=max1;
        }
        int max2=height[n-1];
        for(int i=n-1;i>=0;i--){
            max2=Math.max(max2,height[i]);
            suf[i]=max2;
        }
        int sum=0;
        for(int i=0;i<n;i++){
            if(height[i]<pre[i] && height[i]<suf[i]){
                sum=sum+Math.min(pre[i],suf[i])-height[i];
            }
        }
        return sum;
    }
}