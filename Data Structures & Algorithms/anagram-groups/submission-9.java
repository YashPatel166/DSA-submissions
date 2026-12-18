class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
            HashMap<String, List<String>> s = new HashMap<>();

            for(String str: strs){
                char[] sChar = str.toCharArray();
                Arrays.sort(sChar);
                String str1 = new String(sChar);
                if(!s.containsKey(str1)){
                    s.put(str1, new ArrayList<>());
                }
                s.get(str1).add(str);
            }
            return new ArrayList<>(s.values());
    }
}
