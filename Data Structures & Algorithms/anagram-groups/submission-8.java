class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> list = new HashMap<>();

        for(String s: strs){
            char[] sChar = s.toCharArray();
            Arrays.sort(sChar);
            String sNew = new String(sChar);

            list.putIfAbsent(sNew, new ArrayList<>());
            list.get(sNew).add(s);
        }
        return new ArrayList<>(list.values());
    }
}
