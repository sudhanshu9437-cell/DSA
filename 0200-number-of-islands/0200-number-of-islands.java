class Pair {
    int row;
    int col;

    Pair(int row, int col) {
        this.row = row;
        this.col = col;
    }
}

class Solution {
    public static void bfs(int i, int j, boolean[][] visit, char[][] grid) {
        Queue<Pair> q = new LinkedList<>();
        int m = grid.length;
        int n = grid[0].length;
        q.add(new Pair(i, j));
        visit[i][j] = true;
        while (!q.isEmpty()) {
            Pair f = q.remove();
            if (f.row > 0 && grid[f.row - 1][f.col] == '1' && !visit[f.row - 1][f.col]) {
                q.add(new Pair(f.row - 1, f.col));
                visit[f.row - 1][f.col] = true;
            }

            if (f.row < m - 1 && grid[f.row + 1][f.col] == '1' && !visit[f.row + 1][f.col]) {
                q.add(new Pair(f.row + 1, f.col));
                visit[f.row + 1][f.col] = true;
            }

            if (f.col > 0 && grid[f.row][f.col - 1] == '1' && !visit[f.row][f.col - 1]) {
                q.add(new Pair(f.row, f.col - 1));
                visit[f.row][f.col - 1] = true;
            }

            if (f.col < n - 1 && grid[f.row][f.col + 1] == '1' && !visit[f.row][f.col + 1]) {
                q.add(new Pair(f.row, f.col + 1));
                visit[f.row][f.col + 1] = true;
            }
        }
    }

    public int numIslands(char[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int ans = 0;
        boolean[][] visit = new boolean[m][n];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == '1' && !visit[i][j]) {
                    bfs(i, j, visit, grid);
                    ans++;
                }
            }
        }
        return ans;
    }
}