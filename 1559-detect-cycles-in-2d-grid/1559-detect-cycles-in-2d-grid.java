class Solution {
    public static boolean bfs(int i, int j, int pi, int pj, boolean[][] visit, char[][] grid){
        int m = grid.length;
        int n = grid[0].length;
        if(visit[i][j]) return true;
        visit[i][j] = true;
        int[][] gir = {{-1,0}, {1,0}, {0,-1}, {0,1}};
        for(int[] g : gir){
            int r = i+g[0];
            int c = j+g[1];
            if(r>=0 && r<m && c>=0 && c<n && grid[r][c] == grid[i][j]){
                if(r==pi && c==pj) continue;
                if(bfs(r, c, i, j, visit, grid)) return true;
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
                if(visit[i][j]==false && bfs(i, j, i, j, visit, grid)) return true;
            }
        }
        return false;
    }
}