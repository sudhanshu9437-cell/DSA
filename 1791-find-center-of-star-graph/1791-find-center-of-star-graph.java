class Solution {
    public int findCenter(int[][] edges) {
        int n = edges.length + 2;
        List<List<Integer>> adj = new ArrayList<>();
        for (int k = 0; k < n; k++) {
            adj.add(new ArrayList<>());
        }
        for (int[] j : edges) {
            int u = j[0];
            int v = j[1];
            adj.get(v).add(u);
            adj.get(u).add(v);
        }
        int max = 0;
        int index = -1;
        for (int i = 0; i < adj.size(); i++) {
            if (adj.get(i).size() > max) {
                max = adj.get(i).size();
                index = i;
            }
        }
        return index;
    }
}