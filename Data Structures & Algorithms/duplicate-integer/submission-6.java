class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> hash_Set = new HashSet<Integer>();
        for(int i = 0;i < nums.length;i++)
        {
            hash_Set.add(nums[i]);
        } 
        return !(hash_Set.size() == nums.length);
    }
}
