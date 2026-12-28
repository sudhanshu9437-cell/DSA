class Pair {
    int node;
    double dista;
    Pair(int node, double dista) {
        this.node = node;
        this.dista = dista;
    }
}
class Solution {
    public double maxProbability(int n, int[][] edges, double[] succProb, int start_node, int end_node) {
        List<List<Pair>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        int j=0;
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            double wt = succProb[j++];
            adj.get(u).add(new Pair(v, wt));
            adj.get(v).add(new Pair(u, wt));
        }
        double[] dist = new double[n];
        Arrays.fill(dist, 0.0);
        dist[start_node] = 1;
        PriorityQueue<Pair> pq = new PriorityQueue<>((a, b) -> Double.compare(b.dista, a.dista));
        pq.add(new Pair(start_node, 1));
        while (!pq.isEmpty()) {
            Pair curr = pq.poll();
            int node = curr.node;
            double distance = curr.dista;
            if (distance < dist[node]) {
                continue;
            }
            for (Pair neighbor : adj.get(node)) {
                int adjNode = neighbor.node;
                double weight = neighbor.dista;
                double newDistance = distance * weight;
                if (newDistance > dist[adjNode]) {
                    dist[adjNode] = newDistance;
                    pq.add(new Pair(adjNode, newDistance));
                }
            }
        }
        return dist[end_node];
    }
}