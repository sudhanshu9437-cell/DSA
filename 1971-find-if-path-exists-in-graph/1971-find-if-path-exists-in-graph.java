class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        List<List<Integer>> adj = new ArrayList<>();
        if(source == destination) return true;
        for (int k = 0; k < n; k++) {
            adj.add(new ArrayList<>());
        }
        for (int[] j : edges) {
            int u = j[0];
            int v = j[1];
            adj.get(v).add(u);
            adj.get(u).add(v);
        }
        Queue<Integer> q = new LinkedList<>();
        boolean[] visit = new boolean[n];
        q.add(source);
        visit[source] = true;
        while(!q.isEmpty()){
            int f = q.remove();
            for(int fr : adj.get(f)){
                if(!visit[fr]){
                    if(fr==destination) return true;
                    q.add(fr);
                    visit[fr]=true;
                }
            }
        }
        return false;
    }
}