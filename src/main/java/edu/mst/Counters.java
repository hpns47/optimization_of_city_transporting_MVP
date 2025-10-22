package edu.mst;

public class Counters {
    public long pqPush = 0;
    public long pqPop = 0;
    public long weightComparisons = 0;
    public long edgeRelaxAttempts = 0;

    public long sortComparisons = 0;
    public long findOps = 0;
    public long unionOps = 0;
    public long edgeScans = 0;

    public long total() {
        return pqPush + pqPop + weightComparisons + edgeRelaxAttempts
                + sortComparisons + findOps + unionOps + edgeScans;
    }
}
