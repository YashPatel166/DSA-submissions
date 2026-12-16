class Solution {

    public String encode(List<String> strs) {
        StringBuilder str = new StringBuilder();
        for(String s:strs){
            str.append(s.length()).append("#").append(s);
        }
        return str.toString();
    }

    public List<String> decode(String str) {
        ArrayList<String> strList = new ArrayList<>();
        int i = 0;
        while(i < str.length()){
            int j = str.indexOf("#",i);
            int number = Integer.parseInt(str.substring(i,j));
            i = j + 1;
            strList.add(str.substring(i, number + i));
            i = number + i;
        }
        return strList;
    }
}
