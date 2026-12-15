class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> list = new HashMap<>();

        for(String s: strs){
            char[] charArray = s.toCharArray();
            Arrays.sort(charArray);
            String sortedS = new String(charArray);
            list.putIfAbsent(sortedS, new ArrayList<>());
            list.get(sortedS).add(s);
        }
        return new ArrayList<>(list.values());
    }
}
