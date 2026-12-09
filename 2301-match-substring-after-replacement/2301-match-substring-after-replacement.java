class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] map = new boolean[128][128];

        for (char[] ch : mappings) {
            map[ch[0]][ch[1]] = true;
        }
        for (int i = 0; i <= s.length() - sub.length(); i++) {
            int j = 0;
            int k = i;
            while (j < sub.length()) {
                char oldChar = sub.charAt(j);
                char newChar = s.charAt(k);

                if (oldChar != newChar && !map[oldChar][newChar]) {
                    break;
                }
                k++;
                j++;
            }
            if (j == sub.length()) {
                return true;
            }
        }
        return false;
    }
}