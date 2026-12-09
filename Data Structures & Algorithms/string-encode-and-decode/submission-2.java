class Solution {
    public String encode(List<String> strs) {
        String encoded = new String();

        for (String str : strs) {
            encoded += str.length() + "*";
            encoded += str;
        }

        return encoded;
    }

    public List<String> decode(String str) {
        List<String> strs = new ArrayList<>();
        int index = 0;

        while (index < str.length()) {
            int delimIndex = str.indexOf('*', index);
            int wordLen = Integer.parseInt(str.substring(index, delimIndex));

            int wordStart = delimIndex + 1;
            int wordEnd = wordStart + wordLen;

            strs.add(str.substring(wordStart, wordEnd));
            index = wordEnd;
        }

        return strs;
    }
}
