class Solution {

    public String encode(List<String> strs) {
        StringBuilder encoded_string = new StringBuilder();
        for(String word : strs) {
            encoded_string.append(word.length()).append("#").append(word);
        }
        return encoded_string.toString();
    }

    public List<String> decode(String str) {
        List<String> strs = new ArrayList<>();

        int i = 0;

        while (i < str.length()) {

            int j = i;
            while (str.charAt(j) != '#') {
                j++;
            }
            int length = Integer.parseInt(str.substring(i, j));
            String word = str.substring(j + 1, j + 1 + length);

            strs.add(word);

            i = j + 1 + length;
        }

        return strs;
    }
}
