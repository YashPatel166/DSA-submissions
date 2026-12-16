public class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> list = new HashMap<>();

        for(int i = 0; i < nums.length;i++){
            int num = nums[i];
            int diff = target - num;

            if(list.containsKey(diff)){
                return new int[] {list.get(diff),i};
            }

            list.put(num, i);
        }
        return new int[] {};
    }
}