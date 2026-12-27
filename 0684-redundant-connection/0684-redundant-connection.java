class Solution {
    public boolean dfs(int u, int v, boolean[] visit, List<List<Integer>> adj){
        if(u == v) return true;
        visit[u-1] = true;
        for(int ele : adj.get(u)){
            if(!visit[ele-1]){
                if(dfs(ele, v, visit, adj)) return true;
            }
        }
        return false;
    }
    public int[] findRedundantConnection(int[][] edges) {
        int n = edges.length;
        List<List<Integer>> adj = new ArrayList<>();
        for(int i=0; i<=n; i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0; i<n; i++){
            int u = edges[i][0];
            int v = edges[i][1];
            boolean[] visit = new boolean[n];
            if(dfs(u, v, visit, adj)){
                return edges[i];
            }
            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        return new int[0];
    }
}