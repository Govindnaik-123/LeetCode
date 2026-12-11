class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        if(s.length()>t.length()){
            return false;
        }
        int a=0;
        int b=0;
        for(int i=0;i<t.length();i++){
            char c=t.charAt(i);
            if(b<s.length() && c==s.charAt(b)){
                b=b+1;
            }
            b=Math.max(a+1,b);
            if(a<s.length() && c==s.charAt(a)){
                a++;
            }
        }
        return b>=s.length();
    }
}