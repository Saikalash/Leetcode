class Solution {
    public int subarraySum(int[] a, int k) {
        int n = a.length;
        HashMap<Integer,Integer> h =new HashMap<>();
        h.put(0,1);
        int total =0;
        int count=0;
        for(int i=0;i<n;i++)
        {
            total+=a[i];
            if(h.containsKey(total-k))
            {
                count+=h.get(total-k);

            }
            h.put(total,h.getOrDefault(total,0)+1);
        }
        return count;
    }
}