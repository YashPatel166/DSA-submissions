class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> map1 = new HashMap<>();

        for(String str : strs){
            char[] strArray = str.toCharArray();
            Arrays.sort(strArray);
            String strString = new String(strArray);
            map1.putIfAbsent(strString, new ArrayList<>());
            map1.get(strString).add(str);
        }
        return new ArrayList<>(map1.values());
        
    }
}
