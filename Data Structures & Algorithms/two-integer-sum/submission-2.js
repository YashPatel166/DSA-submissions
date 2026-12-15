class Solution {
    /**
     * @param {number[]} nums
     * @param {number} target
     * @return {number[]}
     */
    twoSum(nums, target) {
        const sol = new Map();

        for(let i = 0; i < nums.length; i++)
        {
            let comp = target - nums[i];

            if(sol.has(comp))
            {
                return[sol.get(comp),i]
            }
            sol.set(nums[i], i);
        }
}
}