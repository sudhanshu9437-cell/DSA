class Solution {
    public List<Boolean> checkIfPrerequisite(int numCourses, int[][] prerequisites, int[][] queries) {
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
            adj.get(u).add(v);
            indegree[v]++;
        }
        Queue<Integer> q = new LinkedList<>();
        for (int i = 0; i < m; i++) {
            if (indegree[i] == 0)
                q.add(i);
        }
        List<Set<Integer>> pre = new ArrayList<>();
        for(int i = 0; i < m; i++){
            pre.add(new HashSet<>());
        }
        while(!q.isEmpty()){
            int f = q.remove();
            for(int ele : adj.get(f)){
                pre.get(ele).add(f);
                pre.get(ele).addAll(pre.get(f));
                indegree[ele]--;
                if(indegree[ele]==0) q.add(ele);
            }
        }
        List<Boolean> ans = new ArrayList<>();
        for(int[] query : queries){
            ans.add(pre.get(query[1]).contains(query[0]));
        }
        return ans;
    }
}