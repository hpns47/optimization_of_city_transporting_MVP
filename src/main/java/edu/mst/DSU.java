package edu.mst;

import java.util.*;

public class DSU {
    private final Map<String,String> parent = new HashMap<>();
    private final Map<String,Integer> rank = new HashMap<>();

    public DSU(List<String> vs) {
        for (String v : vs) { parent.put(v, v); rank.put(v, 0); }
    }

    public String find(String x, Counters c) {
        c.findOps++;
        String p = parent.get(x);
        if (p.equals(x)) return x;
        String r = find(p, c);
        parent.put(x, r);
        return r;
    }

    public void union(String a, String b, Counters c) {
        String ra = find(a, c);
        String rb = find(b, c);
        if (ra.equals(rb)) return;
        c.unionOps++;
        int raR = rank.get(ra), rbR = rank.get(rb);
        if (raR < rbR) parent.put(ra, rb);
        else if (rbR < raR) parent.put(rb, ra);
        else { parent.put(rb, ra); rank.put(ra, raR + 1); }
    }
}
