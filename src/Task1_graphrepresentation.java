/**
 * Undirected, edge-weighted graph built with an adjacency list.
 * Methods: addVertex(v), addEdge(v, w, weight), printAdjacencyList().
 */
static class Edge {
    String to;
    int weight;
    Edge(String to, int weight) {
        this.to = to;
        this.weight = weight;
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
    void printAdjacencyList() {
        for (String v : adj.keySet()) {
            List<Edge> edges = new ArrayList<>(adj.get(v));
            edges.sort(Comparator.comparing(e -> e.to));
            StringBuilder sb = new StringBuilder(v).append(" -> ");
            for (int i = 0; i < edges.size(); i++) {
                Edge e = edges.get(i);
                sb.append(e.to).append("(").append(e.weight).append(")");
                if (i < edges.size() - 1) sb.append(", ");
            }
            IO.println(sb);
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

    IO.println("Task 1: Adjacency List");
    g.printAdjacencyList();
}