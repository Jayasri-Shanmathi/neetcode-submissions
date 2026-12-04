class Solution {
    public boolean hasDuplicate(int[] nums) {
        Map<Integer,Integer>map=new HashMap<>();
        for(int n:nums){
            int val=map.getOrDefault(n,0);
            if (val>0){
                return true;
            }
            map.put(n,1);
        }
        return false;
    }
}