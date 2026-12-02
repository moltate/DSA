
class Solution {
    int[] parent;
    public int find(int x) {
        if (parent[x] != x)
            parent[x] = find(parent[x]);

        return parent[x];
    }
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        parent = new int[n];
        for (int i = 0; i < n; i++)
            parent[i] = i;
        for (List<Integer> p : pairs) {
            int a = find(p.get(0));
            int b = find(p.get(1));
            parent[a] = b;
        }
        Map<Integer, List<Character>> map = new HashMap<>();
        for (int i = 0; i < n; i++) {
            int root = find(i);
            map.putIfAbsent(root, new ArrayList<>());
            map.get(root).add(s.charAt(i));
        }
        for (List<Character> list : map.values())
            Collections.sort(list, Collections.reverseOrder());
        StringBuilder ans = new StringBuilder();
        for (int i = 0; i < n; i++) {
            int root = find(i);
            List<Character> list = map.get(root);
            ans.append(list.remove(list.size() - 1));
        }
        return ans.toString();
    }
}
