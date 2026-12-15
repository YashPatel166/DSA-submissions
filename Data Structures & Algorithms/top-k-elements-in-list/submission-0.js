class Solution {
    /**
     * @param {number[]} nums
     * @param {number} k
     * @return {number[]}
     */
    topKFrequent(nums, k) {
        const m = new Map();
        let res = [];
        for(let n of nums)
        {
            m.set(n, (m.get(n) || 0) + 1)
        }

    let sortedEntries = Array.from(m.entries()).sort((a, b) => b[1] - a[1]);

        return sortedEntries.slice(0, k).map(entry => entry[0]);
    }
}
