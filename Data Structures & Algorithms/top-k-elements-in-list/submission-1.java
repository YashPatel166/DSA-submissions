class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int[] res= new int[k];
        Map<Integer, Integer> s1 = new HashMap<Integer, Integer>();
        for(int i = 0;i < nums.length; i++)
        {
            s1.put(nums[i], s1.getOrDefault(nums[i],0) + 1);
        }

        List<int[]> arr = new ArrayList<>();
        for(Map.Entry<Integer, Integer> entry: s1.entrySet()){
            arr.add(new int[] {entry.getValue(), entry.getKey()});
        }
        arr.sort((a, b) -> b[0] - a[0]);

        
        for(int j = 0; j < k;j++)
        {
            res[j] = arr.get(j)[1];
        }
        return res;
    }
}
