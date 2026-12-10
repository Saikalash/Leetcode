class Solution {
    public int[] productExceptSelf(int[] a) {
        int n = a.length;
        int[] suffix = new int[n];
        int[] prefix = new int[n];
        suffix[n-1] = a[n-1];
        for(int i=n-2;i>=0;i--)
        {
            suffix[i] = suffix[i+1]*a[i];
        }
        prefix[0] = a[0];
        for(int i=1;i<n;i++)
        {
            prefix[i] = prefix[i-1]*a[i];
        }
        int ans[] = new int[n];
        ans[0] = suffix[1];
        ans[n-1] = prefix[n-2];
        for(int i=1;i<n-1;i++)
        {
            ans[i] = prefix[i-1]*suffix[i+1];
        }
        return ans;
    }
}