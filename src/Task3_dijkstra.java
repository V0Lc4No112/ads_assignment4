/**
 * Dijkstra's algorithm on the undirected weighted graph, using a priority queue (min-heap) for vertex selection.
 * Source node: C. Prints the shortest distance and the actual path to every vertex.
 */
static class Edge {
    String to;
    int weight;
    Edge(String to, int weight) {
        this.to = to;
        this.weight = weight;
    }
}
static class NodeDist {
    String vertex;
    int dist;
    NodeDist(String vertex, int dist) {
        this.vertex = vertex;
        this.dist = dist;
    }
}
static class Graph {
    private final Map<String, List<Edge>> adj = new TreeMap<>();

    void addVertex(String v) {
        adj.putIfAbsent(v, new ArrayList<>());
    }
    void addEdge(String v, String w, int weight) {
        addVertex(v);
        addVertex(w);
        adj.get(v).add(new Edge(w, weight));
        adj.get(w).add(new Edge(v, weight));
    }
    private List<Edge> sortedEdges(String v) {
        List<Edge> edges = new ArrayList<>(adj.get(v));
        edges.sort(Comparator.comparing(e -> e.to));
        return edges;
    }
    void dijkstra() {
        Map<String, Integer> dist = new TreeMap<>();
        Map<String, String> prev = new HashMap<>();
        for (String v : adj.keySet()) {
            dist.put(v, Integer.MAX_VALUE);
            prev.put(v, null);
        }
        dist.put("C", 0);
        PriorityQueue<NodeDist> pq =
                new PriorityQueue<>(Comparator.comparingInt(nd -> nd.dist));
        pq.add(new NodeDist("C", 0));
        Set<String> finalized = new HashSet<>();
        while (!pq.isEmpty()) {
            NodeDist cur = pq.poll();
            String u = cur.vertex;
            if (finalized.contains(u)) continue;
            finalized.add(u);

            for (Edge e : sortedEdges(u)) {
                int newDist = dist.get(u) + e.weight;
                if (newDist < dist.get(e.to)) {
                    dist.put(e.to, newDist);
                    prev.put(e.to, u);
                    pq.add(new NodeDist(e.to, newDist));
                }
            }
        }
        for (String v : dist.keySet()) {
            int d = dist.get(v);
            if (d == Integer.MAX_VALUE) {
                System.out.printf("%s -> %s : unreachable%n", "C", v);
                continue;
            }
            LinkedList<String> path = new LinkedList<>();
            for (String at = v; at != null; at = prev.get(at)) {
                path.addFirst(at);
            }
            System.out.printf("%s -> %s : distance %-3d path %s%n",
                    "C", v, d, String.join(" -> ", path));
        }
    }
}
void main() {
    Graph g = new Graph();
    for (String v : new String[]{"A", "B", "C", "D", "E"}) {
        g.addVertex(v);
    }
    g.addEdge("B", "A", 15);
    g.addEdge("C", "A", 1);
    g.addEdge("D", "B", 3);
    g.addEdge("E", "B", 13);
    g.addEdge("A", "E", 9);
    g.addEdge("B", "C", 9);
    g.addEdge("E", "D", 1);
    IO.println("Task 3: Dijkstra from C");
    g.dijkstra();
}