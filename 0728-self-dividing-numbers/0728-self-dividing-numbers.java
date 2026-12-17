class Solution {
    public List<Integer> selfDividingNumbers(int left, int right) {
        ArrayList<Integer>arr=new ArrayList<>();
        for(int i=left;i<=right;i++){
            boolean chakri=false;
            int n=i;
            int m=i;
        while(n>0){
            chakri=false;
            int r=n%10;
            if(r!=0){
                if(m%r==0){
                    chakri=true;
                }else{
                    break;
                }
            }else{
                break;
            }
            n=n/10;
        }
        if(chakri){
            arr.add(i);
        }
        }
        return arr;
    }
}