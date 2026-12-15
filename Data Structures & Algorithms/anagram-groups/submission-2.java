class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> mp = new HashMap<>();
        for(String s : strs)
        {
            char[] charArray = s.toCharArray();
            Arrays.sort(charArray);
            String sortedS = new String(charArray);
            mp.putIfAbsent(sortedS, new ArrayList<>());
            mp.get(sortedS).add(s);
        }
        return new ArrayList<>(mp.values());

    }
}
