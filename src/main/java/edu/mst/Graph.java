package edu.mst;

import java.util.*;

public class Graph {
    public final List<String> vertices;
    public final List<Edge> edges;
    public final Map<String, List<Edge>> adj;

    private Graph(List<String> vertices, List<Edge> edges) {
        this.vertices = Collections.unmodifiableList(vertices);
        this.edges = Collections.unmodifiableList(edges);
        this.adj = buildAdj(vertices, edges);
    }

    public static Graph from(List<String> nodes, List<Edge> edges) {
        LinkedHashSet<String> vs = new LinkedHashSet<>(nodes);
        List<Edge> normalized = new ArrayList<>();


        for (Edge e : edges) {
            if (!vs.contains(e.u) || !vs.contains(e.v)) {
                throw new IllegalArgumentException("Edge references unknown vertex: " + e);
            }
                normalized.add(e);
        }


        return new Graph(new ArrayList<>(vs), normalized);
    }

    private Map<String, List<Edge>> buildAdj(List<String> vs, List<Edge> es) {
        Map<String, List<Edge>> adj = new HashMap<>();
        for (String v : vs) adj.put(v, new ArrayList<>());
        for (Edge e : es) {
            adj.get(e.u).add(e);
            adj.get(e.v).add(new Edge(e.v, e.u, e.weight)); // для неориентированноq графа
        }
        return adj;
    }
}
