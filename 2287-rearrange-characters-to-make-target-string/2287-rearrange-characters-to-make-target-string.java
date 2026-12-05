class Solution {
    public int rearrangeCharacters(String s, String target) {
        HashMap<Character,Integer>map1=new HashMap<>();
        HashMap<Character,Integer>map2=new HashMap<>();
        for(char i:s.toCharArray()){
            map1.put(i,map1.getOrDefault(i,0)+1);
        }
        for(char i:target.toCharArray()){
        map2.put(i,map2.getOrDefault(i,0)+1);
        }
        
        int min1=Integer.MAX_VALUE;
        int min2=Integer.MAX_VALUE;
        int min=Integer.MAX_VALUE;
        for(char i:target.toCharArray()){
            if(!map1.containsKey(i)){
                return 0;
            }else{
            min2=map2.get(i);
            min1=map1.get(i);
            min=Math.min(min,(min1/min2));
            }
        }
        return min;
    }
}