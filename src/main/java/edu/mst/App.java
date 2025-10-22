package edu.mst;

import com.google.gson.*;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class App {
    public static void main(String[] args) throws Exception {
        String in = args.length > 0 ? args[0] : "input.json";
        String out = args.length > 1 ? args[1] : "output.json";

        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        JsonObject input = JsonParser.parseString(Files.readString(Path.of(in))).getAsJsonObject();
        JsonArray graphs = input.getAsJsonArray("graphs");

        JsonArray results = new JsonArray();

        for (JsonElement el : graphs) {
            JsonObject g = el.getAsJsonObject();
            int id = g.get("id").getAsInt();
            List<String> nodes = new ArrayList<>();
            g.getAsJsonArray("nodes").forEach(v -> nodes.add(v.getAsString()));

            List<Edge> edges = new ArrayList<>();
            g.getAsJsonArray("edges").forEach(e -> {
                JsonObject o = e.getAsJsonObject();
                edges.add(new Edge(o.get("from").getAsString(),
                        o.get("to").getAsString(),
                        o.get("weight").getAsInt()));
            });

            Graph graph = Graph.from(nodes, edges);

            // Prim
            Counters primCtr = new Counters();
            long t0 = System.nanoTime();
            List<Edge> primMst = PrimMST.run(graph, primCtr);
            long t1 = System.nanoTime();
            int primCost = primMst.stream().mapToInt(e -> e.weight).sum();

            // Kruskal
            Counters krCtr = new Counters();
            long k0 = System.nanoTime();
            List<Edge> krMst = KruskalMST.run(graph, krCtr);
            long k1 = System.nanoTime();
            int krCost = krMst.stream().mapToInt(e -> e.weight).sum();

            // базовые проверки
            if (primMst.size() != graph.vertices.size() - 1 || krMst.size() != graph.vertices.size() - 1) {
                throw new IllegalStateException("MST does not have V-1 edges for graph " + id);
            }
            if (primCost != krCost) {
                throw new IllegalStateException("Prim and Kruskal costs differ on graph " + id + ": " + primCost + " vs " + krCost);
            }

            JsonObject one = new JsonObject();
            one.addProperty("graph_id", id);

            JsonObject stats = new JsonObject();
            stats.addProperty("vertices", graph.vertices.size());
            stats.addProperty("edges", graph.edges.size());
            one.add("input_stats", stats);

            one.add("prim", algoBlock(primMst, primCost, primCtr.total(), (t1 - t0) / 1_000_000.0));
            one.add("kruskal", algoBlock(krMst, krCost, krCtr.total(), (k1 - k0) / 1_000_000.0));

            results.add(one);




            System.out.printf(Locale.US,
                    "Graph %d: V=%d E=%d | cost=%d | Prim time=%.3f ms ops=%d | Kruskal time=%.3f ms ops=%d%n",
                    id, graph.vertices.size(), graph.edges.size(), primCost,
                    (t1 - t0) / 1_000_000.0, primCtr.total(),
                    (k1 - k0) / 1_000_000.0, krCtr.total());
        }

        JsonObject outRoot = new JsonObject();
        outRoot.add("results", results);
        Files.writeString(Path.of(out), gson.toJson(outRoot));
    }

    private static JsonObject algoBlock(List<Edge> mst, int cost, long ops, double ms) {
        JsonObject o = new JsonObject();
        JsonArray arr = new JsonArray();
        for (Edge e : mst) {
            JsonObject je = new JsonObject();
            je.addProperty("from", e.u);
            je.addProperty("to", e.v);
            je.addProperty("weight", e.weight);
            arr.add(je);
        }
        o.add("mst_edges", arr);
        o.addProperty("total_cost", cost);
        o.addProperty("operations_count", ops);
        o.addProperty("execution_time_ms", round3(ms));
        return o;
    }


    private static double round3(double x) {
        return Math.round(x * 1000.0) / 1000.0;
    }
}
