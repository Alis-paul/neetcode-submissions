class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();
        for(int i = 0; i < strs.length; i++){
            char[] a = strs[i].toCharArray();
            Arrays.sort(a);
            String k = new String(a);
            if (!map.containsKey(k)) {
                map.put(k, new ArrayList<>());
            }
            map.get(k).add(strs[i]);
        }
        return new ArrayList<>(map.values());
    }
}