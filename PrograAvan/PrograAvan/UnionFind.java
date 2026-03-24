package PrograAvan;
class UnionFind {
    private int[] parent;
    private int[] rank;
    private int count;

    public UnionFind(int n) {
        parent = new int[n];
        rank = new int[n];
        count = n;

        for (int i = 0; i < n; i++) {
            parent[i] = i; // cada nodo es su propio padre
            rank[i] = 0;
        }
    }
}

