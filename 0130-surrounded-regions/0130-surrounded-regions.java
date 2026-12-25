class Solution {
    public void solve(char[][] board) {
        int m = board.length;
        int n = board[0].length;
        Queue<int[]> q = new LinkedList<>();
        int[][] gir = {{-1,0}, {1,0}, {0,-1}, {0,1}};
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if(board[i][j] == 'O'){
                    if(i==0 || i==m-1 || j==0 || j==n-1){
                        board[i][j] = 'Z';
                        q.add(new int[]{i, j});
                    }
                }
            }
        }
        while(!q.isEmpty()){
            int[] f = q.remove();
            for(int[] g : gir){
                int r = f[0]+g[0];
                int c = f[1]+g[1];
                if(r>=0 && r<m && c>=0 && c<n && board[r][c] == 'O'){
                    board[r][c] = 'Z';
                    q.add(new int[]{r, c});
                }
            }
        }
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if(board[i][j] == 'Z') board[i][j]='O';
                else if(board[i][j] == 'O') board[i][j]='X';
            }
        }
    }
}