class Solution {
    /**
     * @param {number[]} nums
     * @return {boolean}
     */
    hasDuplicate(nums) {
        const s = new Set();

        for(let count of nums)
        {
            s.add(count)
        }

        if(s.size !== nums.length)
        {
            return true
        }
        return false
    }
}














       
