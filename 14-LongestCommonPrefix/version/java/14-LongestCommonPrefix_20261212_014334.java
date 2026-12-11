// Last updated: 12/12/2026, 01:43:34
class Solution {
    public String longestCommonPrefix(String[] strs) {
        StringBuilder sb = new StringBuilder();
        Arrays.sort(strs);
        String first = strs[0];
        String last = strs[strs.length - 1];
        for (int i = 0; i < first.length(); i++) {
            if (first.charAt(i) != last.charAt(i))
                break;
            sb.append(first.charAt(i));
        }
        return sb.toString();

    }
}