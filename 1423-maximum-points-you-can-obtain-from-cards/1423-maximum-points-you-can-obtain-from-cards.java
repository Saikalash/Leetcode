class Solution {
    public int maxScore(int[] c, int k) {
        int n = c.length;
        int lsum=0;
        int rsum=0;
        for(int i=0;i<k;i++)
        {
            lsum += c[i];
        }
        int max = lsum;
        int j = n-1;
        for(int i=k-1;i>=0;i--)
        {
            lsum-=c[i];
            rsum+=c[j--];
            max = Math.max(max,lsum+rsum);
        }
        return max;
    }
}