class Solution {
    public int minDeletion(String s, int k) {
        int[] count = new int[26];
        Arrays.fill(count, 0);

        for(int i = 0; i < s.length(); i++){
            int temp = s.charAt(i) - 'a';
            count[temp]++;
        }

        Arrays.sort(count);
        int d = count.length - k;
        if (d <= 0) return 0;
        int ans = 0;
        for (int i = 0; i < d; i++) ans += count[i];
        return ans;
    }
}