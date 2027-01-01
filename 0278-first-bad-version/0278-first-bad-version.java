/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int M = 1, N = n, ans = 0, temp = 0;
        while(M <= N){
            temp = M + ((N-M) >> 1);
            boolean bad = isBadVersion(temp);
            if(bad){
                ans = temp;
                N = temp - 1;
            }else{
                M = temp + 1;
            }
        }
        return ans;
    }
}