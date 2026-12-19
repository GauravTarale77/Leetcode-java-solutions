class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int j = 0;
        for(int i = 0; i < words.length; i++){
            String str = words[i];
            int k = 0;
            while(j < s.length()){
                if(k >= str.length()){
                    break;
                }
                if(s.charAt(j) == str.charAt(k)){
                    k++;
                    j++;
                }else{
                    return false;
                }
            }
            if(j == s.length() && k == str.length()){
                return true;
            }
        }
        return false;
    }
}