public class Solution {
    public int longestConsecutive(int[] nums) {
        int longest = 0;
        if(nums.length == 0) return 0;

        Set<Integer> st = new HashSet<>();

        for(int num : nums)
        {
            st.add(num);
        }

        for(int num : nums)
        {
            if(!st.contains(num - 1))
            {
                int length = 1;
                while(st.contains(num + length))
                {
                    length++;
                }
                longest = Math.max(longest, length);
            }
        }
        return longest;
    }
}







































     