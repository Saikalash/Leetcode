class Solution {
    public int subarraySum(int[] a, int k) {
        int n = a.length;
        int sum =0;
        int count=0;
        for(int i=0;i<n;i++)
        {
            sum=0;
            for(int j=i;j<n;j++)
            {
                sum+=a[j];
                if(sum==k)
                {
                    count++;
                    //break;
                }
            }
        }
        return count;
        
    }
}