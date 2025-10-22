package edu.mst;

import java.util.*;

public class KruskalMST {
    public static List<Edge> run(Graph g, Counters c) {
        List<Edge> edges = new ArrayList<>(g.edges);

        Comparator<Edge> cmp = (e1, e2) -> {
            c.sortComparisons++;
            int byW = Integer.compare(e1.weight, e2.weight);
            if (byW != 0) return byW;
            int u = e1.u.compareTo(e2.u);
            if (u != 0) return u;
            return e1.v.compareTo(e2.v);
        };
        edges.sort(cmp);

        DSU dsu = new DSU(g.vertices);
        List<Edge> mst = new ArrayList<>();

        for (Edge e : edges) {
            c.edgeScans++;
            String ru = dsu.find(e.u, c);
            String rv = dsu.find(e.v, c);
            if (!ru.equals(rv)) {
                dsu.union(ru, rv, c);
                mst.add(e);
                if (mst.size() == g.vertices.size() - 1) break;
            }
        }
        return mst;
    }
}
