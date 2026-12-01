class Solution {
    public int numIdenticalPairs(int[] nums) {
        int count=0;
       HashMap<Integer,Integer>map=new HashMap<>();
       for(int i:nums){
        map.put(i,map.getOrDefault(i,0)+1);
       }
       for(HashMap.Entry<Integer,Integer>e:map.entrySet()){
        int n=e.getValue();
        count=count+(n*(n-1)/2);
       }
        return count;
    }
}