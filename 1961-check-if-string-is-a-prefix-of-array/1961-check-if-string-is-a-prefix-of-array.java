class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int count=0;
      for(String st:words){
        for(int i=0;i<st.length();i++){
            if(count<s.length()&& st.charAt(i)==s.charAt(count)){
                count++;
            }else{
                return false;
            }
        }
        if(count==s.length()){
            return true;
        }
      }
      return false;
    }
}