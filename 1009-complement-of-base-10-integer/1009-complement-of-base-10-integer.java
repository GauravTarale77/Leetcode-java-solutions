class Solution {
    public int bitwiseComplement(int n) {
        int bitCount = Integer.toBinaryString(n).length();
        int temp = (1 << bitCount) - 1;
        return n ^ temp;
    }
}