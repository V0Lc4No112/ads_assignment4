/**
 * DFS (recursion) and BFS (queue) on the undirected weighted graph. Traversals start from node B.
 * Report question - shortest path in an UNWEIGHTED graph:
 * BFS is better suited. It explores the graph level by level, so the
 * first time it reaches a vertex, it has used the minimum number of edges.
 * DFS dives deep and may reach a vertex through a longer path first, so it gives no shortest-path guarantee.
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
    private List<Edge> sortedEdges(String v) {
        List<Edge> edges = new ArrayList<>(adj.get(v));
        edges.sort(Comparator.comparing(e -> e.to));
        return edges;
    }
    List<String> dfs() {
        List<String> order = new ArrayList<>();
        Set<String> visited = new HashSet<>();
        dfsVisit("B", visited, order);
        return order;
    }
    private void dfsVisit(String v, Set<String> visited, List<String> order) {
        visited.add(v);
        order.add(v);
        for (Edge e : sortedEdges(v)) {
            if (!visited.contains(e.to)) {
                dfsVisit(e.to, visited, order);
            }
        }
    }
    List<String> bfs() {
        List<String> order = new ArrayList<>();
        Set<String> visited = new HashSet<>();
        Queue<String> queue = new LinkedList<>();
        queue.add("B");
        visited.add("B");
        while (!queue.isEmpty()) {
            String v = queue.poll();
            order.add(v);
            for (Edge e : sortedEdges(v)) {
                if (!visited.contains(e.to)) {
                    visited.add(e.to);
                    queue.add(e.to);
                }
            }
        }
        return order;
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
    IO.println("Task 2: Traversal from B");
    IO.println("DFS: " + String.join(" -> ", g.dfs()));
    IO.println("BFS: " + String.join(" -> ", g.bfs()));
}