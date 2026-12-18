class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashSet<Integer> seen = new HashSet<>();

        for(int num: nums){
           if(!seen.add(num)){
            return true;
           } 
           seen.add(num);
        }
        return false;
    }
}