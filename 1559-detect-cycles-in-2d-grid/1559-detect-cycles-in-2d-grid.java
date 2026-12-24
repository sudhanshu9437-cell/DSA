class Solution {
    public static boolean bfs(int i, int j, boolean[][] visit, char[][] grid){
        int m = grid.length;
        int n = grid[0].length;
        Queue<int[]> q = new LinkedList<>();
        visit[i][j] = true;
        int[][] gir = {{-1,0}, {1,0}, {0,-1}, {0,1}};
        q.add(new int[]{i, j, -1, -1});
        while(!q.isEmpty()){
            int[] f = q.remove();
            for(int[] g : gir){
                int r = f[0]+g[0];
                int c = f[1]+g[1];
                if(r>=0 && r<m && c>=0 && c<n && grid[r][c] == grid[i][j]){
                    if(r==f[2] && c==f[3]) continue;
                    if(visit[r][c]==true) return true;
                    visit[r][c] = true;
                    q.add(new int[]{r, c, f[0], f[1]});
                }
            }
        }
        return false;

    }
    public boolean containsCycle(char[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        boolean[][] visit = new boolean[m][n];
        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(visit[i][j]==false && bfs(i, j, visit, grid)) return true;
            }
        }
        return false;
    }
}
