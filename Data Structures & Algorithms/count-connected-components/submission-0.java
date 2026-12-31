class Solution {
    public void util(int[][] graph, boolean[] visited, int u) {
        visited[u] = true;
        for (int v=0; v<graph.length; v++) {
            if (graph[u][v] == 1 && !visited[v]) {
                util(graph, visited, v);
            }
        }
    }
    public int countComponents(int n, int[][] edges) {
        int[][] graph = new int[n][n];
        boolean[] visited = new boolean[n];
        for (int i=0; i<edges.length; i++) {
            graph[edges[i][1]][edges[i][0]] = 1;
            graph[edges[i][0]][edges[i][1]] = 1;
        }
        int ans = 0;
        for (int i=0; i<n; i++) {
            if (!visited[i]){
                util(graph, visited, i);
                ans++;
            }
        }
        return ans;
    }
}
