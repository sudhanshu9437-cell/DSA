class Solution {
    public boolean bfs(int i, int[] color, List<List<Integer>> adj){
        Queue<int[]> q = new LinkedList<>();
        color[i] = 1;
        q.add(new int[]{i, color[i]});
        while(!q.isEmpty()){
            int[] f = q.remove();
            for(int ele : adj.get(f[0])){
                if(f[1] == color[ele]) return false;
                if(color[ele]==-1){
                    color[ele] = f[1]%2 + 1;
                    q.add(new int[]{ele, color[ele]});
                }
            }
        }
        return true;
    }
    public boolean possibleBipartition(int n, int[][] dislikes) {
        List<List<Integer>> adj = new ArrayList<>();
        for(int i=0; i<=n; i++){
            adj.add(new ArrayList<>());
        }
        for(int[] ele : dislikes){
            adj.get(ele[0]).add(ele[1]);
            adj.get(ele[1]).add(ele[0]);
        }
        int[] color = new int[n+1];
        Arrays.fill(color, -1);
        for(int i=1; i<=n; i++){
            if(color[i]==-1){
                if(!bfs(i, color, adj)) return false;
            }
        }
        return true;
    }
}