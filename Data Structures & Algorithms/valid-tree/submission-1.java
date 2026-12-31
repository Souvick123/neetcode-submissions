class Solution {
    public boolean util(int[][] graph, boolean[] visited, int parent, int u) {
        visited[u] = true;
        for (int v=0; v<graph.length; v++) {
            if (graph[u][v] == 1) {
                if (!visited[v]) {
                    if (util(graph, visited, u, v)) return true;
                } else if (v != parent) return true;
            }
        }
        return false;
    }
    public boolean validTree(int n, int[][] edges) {
        int[][] graph = new int[n][n];
        boolean[] visited = new boolean[n];
        for (int i=0; i<edges.length; i++) {
            graph[edges[i][1]][edges[i][0]] = 1;
            graph[edges[i][0]][edges[i][1]] = 1;
        }

        if (util(graph, visited, -1, 0)) return false;
        for (int i=1; i<n; i++) {
            if (!visited[i]) return false;
        }
        return true;
    }
}
