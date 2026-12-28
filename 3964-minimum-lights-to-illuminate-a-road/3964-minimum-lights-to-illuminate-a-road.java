class Solution {
    public int minLights(int[] lights) {
        int n=lights.length;
        int pre[]=new int[n+1];
        for(int i=0;i<n;i++){
            if(lights[i]>0){
            int st=Math.max(0,i-lights[i]);
            int end=Math.min(n-1,i+lights[i]);
            pre[st]++;
            pre[end+1]--;
            }
        }
        for(int i=1;i<n;i++){
            pre[i]=pre[i]+pre[i-1];
        }
        int count=0;
        int j=0;
        while(j<n){
            if(pre[j]>0){
                j++;
            }else{
                count++;
                j=j+3;
            }
        }

        return count;
    }
}