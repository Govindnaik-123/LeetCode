class Solution {
    public String resultingString(String s) {
       StringBuilder res=new StringBuilder();
       for(char i:s.toCharArray()){
        if(res.length()>0){
            int a=Math.abs(res.charAt(res.length()-1)-i);
            if(a==1 || a==25){
                res.deleteCharAt(res.length()-1);
                continue;
            }
        }
        res.append(i);
       }
       return res.toString();
    }
}