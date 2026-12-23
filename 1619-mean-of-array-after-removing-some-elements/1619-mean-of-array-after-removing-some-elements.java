class Solution {
    public double trimMean(int[] arr) {
        Arrays.sort(arr);
        int n=arr.length;
        int start=n/20;
        double sum=0;
        for(int i=start;i<n-start;i++){
            sum=sum+arr[i];
        }
        return sum/(n-2*start);
    }
}