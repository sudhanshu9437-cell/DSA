class Solution {
    public static boolean bfs(int i, int[] color, int[][] graph){
        Queue<int[]> q = new LinkedList<>();
        color[i] = 1;
        q.add(new int[]{i, color[i]});
        while(!q.isEmpty()){
            int[] f = q.remove();
            for(int ele : graph[f[0]]){
                if(f[1] == color[ele]) return false;
                if(color[ele]==-1){
                    color[ele] = f[1]%2 + 1;
                    q.add(new int[]{ele, color[ele]});
                }
            }
        }
        return true;
    }

    public boolean isBipartite(int[][] graph) {
        int n = graph.length;
        int[] color = new int[n];
        Arrays.fill(color, -1);
        for (int i = 0; i < n; i++) {
            if (color[i] == -1) {
                if (!bfs(i, color, graph))
                    return false;
            }
        }
        return true;
    }
}