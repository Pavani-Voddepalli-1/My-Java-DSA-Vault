class Solution {
    public String customSortString(String order, String s) {
        int[] cnt = new int[26];
        for (int i = 0; i < s.length(); i++) cnt[s.charAt(i) - 'a']++;
        StringBuilder sb = new StringBuilder(s.length());
        for (int i = 0; i < order.length(); i++) {
            char c = order.charAt(i);
            int k = c - 'a';
            while (cnt[k]-- > 0) sb.append(c);
        }
        for (int i = 0; i < 26; i++) {
            while (cnt[i]-- > 0) sb.append((char) ('a' + i));
        }
        return sb.toString();
    }
}