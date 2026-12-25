class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        int m = numCourses;
        int n = prerequisites.length;
        int[] indegree = new int[m];
        List<List<Integer>> adj = new ArrayList<>();
        for (int k = 0; k < m; k++) {
            adj.add(new ArrayList<>());
        }
        for (int[] j : prerequisites) {
            int u = j[0];
            int v = j[1];

            adj.get(v).add(u);
            indegree[u]++;
        }
        Queue<Integer> q = new LinkedList<>();
        for (int i = 0; i < m; i++) {
            if (indegree[i] == 0)
                q.add(i);
        }
        ArrayList<Integer> ans = new ArrayList<>();
        while (!q.isEmpty()) {
            int f = q.remove();
            ans.add(f);
            for (int fr : adj.get(f)) {
                indegree[fr]--;
                if (indegree[fr] == 0)
                    q.add(fr);
            }
        }
        if(m == ans.size()){
            int[] arr = ans.stream().mapToInt(Integer::intValue).toArray();
            return arr;
        }
        int[] arr = new int[0];
        return arr;
    }
}