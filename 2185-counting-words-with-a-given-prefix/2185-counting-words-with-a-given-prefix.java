class Solution {
    public int prefixCount(String[] words, String pref) {
        int count=0;
        for(int i=0;i<words.length;i++){
            int c=0;
            for(int j=0;j<pref.length();j++){
                if(!words[i].contains(pref)){
                    break;
                }

                else{
                    if(pref.charAt(j)==words[i].charAt(j)){
                    c++;
                }
                }
            }
            if(c==pref.length()){
                count++;
            }
        }
        return count;
    }
}