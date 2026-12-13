class Solution {
    public String replaceDigits(String s) {
        char[] ch = s.toCharArray();

        for(int i = 1; i < s.length(); i += 2){
            ch[i] = (char)(ch[i] + ch[i - 1] - '0');
        }
        return new String(ch);
    }
}