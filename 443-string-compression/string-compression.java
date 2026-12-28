class Solution {
    public int compress(char[] chars) {
        int i = 0, res = 0;
        while (i < chars.length) {
            int gl = 1;
            while (i + gl < chars.length && chars[i + gl] == chars[i]) {
                gl++;
            }
            chars[res++] = chars[i];
            if (gl > 1) {
                for (char c : Integer.toString(gl).toCharArray()) {
                    chars[res++] = c;
                }
            }
            i += gl;
        }
        return res;
    }
}