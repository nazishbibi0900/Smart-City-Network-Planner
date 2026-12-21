

package smartcity.algorithms;

public class DisjointSet {

    private int[] parent;
    private int[] rank;

    // Constructor
    public DisjointSet(int size) {

        parent = new int[size];
        rank = new int[size];

        for (int i = 0; i < size; i++) {

            parent[i] = i;
            rank[i] = 0;

        }
    }

    // Find operation with path compression
    public int find(int x) {

        if (parent[x] != x) {

            parent[x] = find(parent[x]);

        }

        return parent[x];
    }

    // Union operation with rank
    public boolean union(int x, int y) {

        int rootX = find(x);
        int rootY = find(y);

        // Already in same set
        if (rootX == rootY) {

            return false;
        }

        // Union by rank
        if (rank[rootX] < rank[rootY]) {

            parent[rootX] = rootY;

        } else if (rank[rootX] > rank[rootY]) {

            parent[rootY] = rootX;

        } else {

            parent[rootY] = rootX;

            rank[rootX]++;

        }

        return true;
    }

    // Check whether two elements belong to same set
    public boolean connected(int x, int y) {

        return find(x) == find(y);
    }

}
