class Solution {
    public String encode(List<String> strs) {
        StringBuilder result = new StringBuilder();

        for (String s : strs) {
            result.append(s.length()).append('#').append(s);
        }

        return result.toString();
    }

    public List<String> decode(String encoded) {
        List<String> result = new ArrayList<>();
        int i = 0;

        while (i < encoded.length()) {
            int separator = encoded.indexOf('#', i);
            int length = Integer.parseInt(encoded.substring(i, separator));

            int start = separator + 1;
            int end = start + length;
            result.add(encoded.substring(start, end));

            i = end;
        }

        return result;
    }
}