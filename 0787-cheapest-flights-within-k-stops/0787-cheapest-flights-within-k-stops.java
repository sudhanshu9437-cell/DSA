class Pair implements Comparable<Pair> {
    int r, d, c;

    Pair(int r, int d, int c) {
        this.r = r;
        this.d = d;
        this.c = c;
    }

    public int compareTo(Pair p) {
        return Integer.compare(this.d, p.d);
    }
}

class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {

        List<List<Pair>> adj = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] ele : flights) {
            adj.get(ele[0]).add(new Pair(ele[1], ele[2], 0));
        }

        int[][] dist = new int[n][k + 2];

        for (int i = 0; i < n; i++) {
            Arrays.fill(dist[i], Integer.MAX_VALUE);
        }

        PriorityQueue<Pair> pq = new PriorityQueue<>();

        dist[src][0] = 0;
        pq.add(new Pair(src, 0, 0));

        while (!pq.isEmpty()) {

            Pair curr = pq.poll();

            int node = curr.r;
            int cost = curr.d;
            int stops = curr.c;

            if (node == dst) return cost;

            if (stops == k + 1) continue;

            if (cost > dist[node][stops]) continue;

            for (Pair route : adj.get(node)) {

                int newNode = route.r;
                int newCost = cost + route.d;
                int newStops = stops + 1;

                if (newCost < dist[newNode][newStops]) {

                    dist[newNode][newStops] = newCost;

                    pq.add(new Pair(newNode, newCost, newStops));
                }
            }
        }

        return -1;
    }
}