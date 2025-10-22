package edu.mst;

import java.util.*;

public class PrimMST {
    private static class Item {
        String from, to;
        int w;
        Item(String f, String t, int w){ this.from=f; this.to=t; this.w=w; }
    }

    public static List<Edge> run(Graph g, Counters c) {
        if (g.vertices.isEmpty()) return List.of();

        // старт с первой вершины
        String start = g.vertices.get(0);
        Set<String> in = new HashSet<>();
        in.add(start);

        PriorityQueue<Item> pq = new PriorityQueue<>((a,b) -> {
            c.weightComparisons++;
            return Integer.compare(a.w, b.w);
        });

        for (Edge e : g.adj.get(start)) {
            pq.add(new Item(start, e.v, e.weight)); c.pqPush++;
        }

        List<Edge> mst = new ArrayList<>();
        while (mst.size() < g.vertices.size() - 1 && !pq.isEmpty()) {
            Item it = pq.poll(); c.pqPop++;
            if (in.contains(it.to)) continue;
            mst.add(new Edge(it.from, it.to, it.w));
            in.add(it.to);

            for (Edge e : g.adj.get(it.to)) {
                c.edgeRelaxAttempts++;
                if (!in.contains(e.v)) { pq.add(new Item(it.to, e.v, e.weight)); c.pqPush++; }
            }
        }
        return mst;
    }
}
