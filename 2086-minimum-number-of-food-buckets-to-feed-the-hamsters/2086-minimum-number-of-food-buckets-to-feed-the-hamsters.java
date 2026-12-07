class Solution {
    public int minimumBuckets(String hamsters) {
        int ans = 0;
        int n = hamsters.length();
        char[] ch = hamsters.toCharArray();

        for(int i = 0; i < n; i++){
            if(ch[i] == 'H'){
                if((i > 0 && ch[i-1] == 'G') || (i+1 < n && ch[i+1] == 'G')){
                    continue;
                }
                if(i+1 < n && ch[i+1] == '.'){
                    ch[i+1] = 'G';
                    ans++;
                }else if(i > 0 && ch[i-1] == '.'){
                    ch[i-1] = 'G';
                    ans++;
                }else{
                    return -1;
                }
            }
        }
        return ans;
    }
}