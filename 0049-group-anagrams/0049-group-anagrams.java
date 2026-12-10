
class Solution {
    public List<List<String>> groupAnagrams(String[] s) {
        HashMap<String, List<String>> h = new HashMap<>();

        for (int i = 0; i < s.length; i++) {
            char c[] = s[i].toCharArray();
            Arrays.sort(c);

            String x = new String(c);

            if (h.containsKey(x)) {
                h.get(x).add(s[i]);
            } else {
                h.put(x, new ArrayList<>());
                h.get(x).add(s[i]);
            }
        }

        return new ArrayList<>(h.values());
    }
}
