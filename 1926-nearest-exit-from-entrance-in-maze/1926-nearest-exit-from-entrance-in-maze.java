class Solution {
    public int nearestExit(char[][] maze, int[] entrance) {
        int m = maze.length;
        int n = maze[0].length;
        Queue<int[]> q = new LinkedList<>();
        int[][] gir = {{-1,0,1}, {1,0,1}, {0,-1,1}, {0,1,1}};
        boolean[][] visit = new boolean[m][n];
        q.add(new int[]{entrance[0], entrance[1], 0});
        visit[entrance[0]][entrance[1]] = true;
        while(!q.isEmpty()){
            int[] f = q.remove();
            for(int[] d : gir){
                int r = f[0]+d[0];
                int c = f[1]+d[1];
                int t = f[2]+d[2];
                if(r>=0 && r<m && c>=0 && c<n && !visit[r][c] && maze[r][c]=='.'){
                    if(r==0 || r==m-1 || c==0 || c==n-1) return t;
                    q.add(new int[]{r, c, t});
                    visit[r][c] = true;
                }
            }
        }
        return -1;
    }
}