class Solution {
    int[] parent;
    int[] size;
    public int find(int x){
        if(parent[x] != x) parent[x] = find(parent[x]);
        return parent[x];
    }
    public void union(int x, int y) {
        int rootX = find(x), rootY = find(y);
        if (rootX == rootY) return;
        if (size[rootX] < size[rootY]) {
            parent[rootX] = rootY;
            size[rootY] += size[rootX];
        } else {
            parent[rootY] = rootX;
            size[rootX] += size[rootY];
        }
    }
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        parent = new int[n];
        size = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }
        boolean[] result = new boolean[requests.length];
        for (int i = 0; i < requests.length; i++) {
            int u = requests[i][0], v = requests[i][1];
            boolean allowed = true;
            for (int[] restriction : restrictions) {
                int x = restriction[0], y = restriction[1];
                int rootU = find(u), rootV = find(v), rootX = find(x), rootY = find(y);
                if ((rootU == rootX && rootV == rootY) || (rootU == rootY && rootV == rootX)){
                    allowed = false;
                    break;
                }
            }

            if (allowed){
                union(u, v);
                result[i] = true;
            }else result[i] = false;
        }
        return result;
    }
}