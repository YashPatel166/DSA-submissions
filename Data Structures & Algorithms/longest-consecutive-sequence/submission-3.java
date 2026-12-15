public class Solution {
    public int longestConsecutive(int[] nums) {
        if (nums.length == 0) return 0;
        
        Set<Integer> data = new HashSet<>();
        for (int num : nums) {
            data.add(num); 
        }
        int longest = 0;

        for(int num : nums)
        {
            if(!data.contains(num - 1))
            {
                int length = 1;

                while(data.contains(num + length))
                {
                    length++;
                }
                longest = Math.max(longest, length);
            }

        }
        return longest;
    }
}
