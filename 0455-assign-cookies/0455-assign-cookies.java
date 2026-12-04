class Solution {
    public int findContentChildren(int[] g, int[] s) {
        int ans = 0;
        HashSet<Integer> set = new HashSet<>();
        for(int i = 0; i < s.length; i++){
            set.add(s[i]);
        }
        for(int i = 0; i < g.length; i++){
            if(set.contains(g[i])){
                ans++;
                set.remove(g[i]);
            }
        }
        
        return ans;
    }
}