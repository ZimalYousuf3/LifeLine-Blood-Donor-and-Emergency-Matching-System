package structures;

public class Graph {
    int V;
    Node[] adj;
    String[] names;
    public int[] routePoints = new int[0];
    public int routeKm;

    public Graph(int V) {
        this.V = V;
        adj = new Node[V];
        names = new String[V];
    }

    public void setName(int i, String name) {
        names[i] = name;
    }

    public void addEdge(int u, int v, int w) {
        Node a = new Node(v, w);
        a.next = adj[u];
        adj[u] = a;

        Node b = new Node(u, w);
        b.next = adj[v];
        adj[v] = b;
    }

    public void display() {
        for (int i = 0; i < V; i++) {
            System.out.print(names[i] + " -> ");
            Node temp = adj[i];
            while (temp != null) {
                System.out.print(names[temp.data] + "(" + temp.weight + "km) -> ");
                temp = temp.next;
            }
            System.out.println("null");
        }
    }

    public void bfs(int start) {
        boolean[] visited = new boolean[V];
        int[] queue = new int[V];
        int front = 0, rear = 0;

        visited[start] = true;
        queue[rear++] = start;

        System.out.print("BFS from " + names[start] + ": ");
        while (front < rear) {
            int u = queue[front++];
            System.out.print(names[u] + " -> ");

            Node temp = adj[u];
            while (temp != null) {
                int v = temp.data;
                if (!visited[v]) {
                    visited[v] = true;
                    queue[rear++] = v;
                }
                temp = temp.next;
            }
        }
        System.out.println("done");
    }

    public void dfs(int start) {
        boolean[] visited = new boolean[V];
        System.out.print("DFS from " + names[start] + ": ");
        dfsVisit(start, visited);
        System.out.println("done");
    }

    void dfsVisit(int u, boolean[] visited) {
        visited[u] = true;
        System.out.print(names[u] + " -> ");

        Node temp = adj[u];
        while (temp != null) {
            int v = temp.data;
            if (!visited[v]) {
                dfsVisit(v, visited);
            }
            temp = temp.next;
        }
    }

        public String dijkstra(int src, int dest) {
        int INF = 999999;
        int[] dist = new int[V];
        int[] parent = new int[V];
        boolean[] done = new boolean[V];

        for (int i = 0; i < V; i++) {
            dist[i] = INF;
            parent[i] = -1;
        }
        dist[src] = 0;

        for (int count = 0; count < V; count++) {
            int u = -1;
            for (int i = 0; i < V; i++) {
                if (!done[i] && (u == -1 || dist[i] < dist[u])) {
                    u = i;
                }
            }
            if (u == -1 || dist[u] == INF) {
                break;
            }
            done[u] = true;

            Node temp = adj[u];
            while (temp != null) {
                int v = temp.data;
                if (!done[v] && dist[u] + temp.weight < dist[v]) {
                    dist[v] = dist[u] + temp.weight;
                    parent[v] = u;
                }
                temp = temp.next;
            }
        }

        if (dist[dest] == INF) {
            routePoints = new int[0];
            return "No route found";
        }

        int[] path = new int[V];
        int len = 0;
        int cur = dest;
        while (cur != -1) {
            path[len++] = cur;
            cur = parent[cur];
        }

        routePoints = new int[len];
        for (int i = 0; i < len; i++) {
            routePoints[i] = path[len - 1 - i];
        }
        routeKm = dist[dest];

        String result = "";
        for (int i = len - 1; i >= 0; i--) {
            result = result + names[path[i]];
            if (i > 0) {
                result = result + " -> ";
            }
        }
        return result + " (" + dist[dest] + " km)";
    }

    public int getV() {
        return V;
    }

    public String getName(int i) {
        return names[i];
    }

    public int getWeight(int u, int v) {
        Node temp = adj[u];
        while (temp != null) {
            if (temp.data == v) {
                return temp.weight;
            }
            temp = temp.next;
        }
        return -1;
    }

    public int[] bfsOrder(int start) {
        boolean[] visited = new boolean[V];
        int[] queue = new int[V];
        int front = 0, rear = 0;

        visited[start] = true;
        queue[rear++] = start;

        while (front < rear) {
            int u = queue[front++];
            Node temp = adj[u];
            while (temp != null) {
                int v = temp.data;
                if (!visited[v]) {
                    visited[v] = true;
                    queue[rear++] = v;
                }
                temp = temp.next;
            }
        }

        int[] result = new int[rear];
        for (int i = 0; i < rear; i++) {
            result[i] = queue[i];
        }
        return result;
    }

    int[] dfsList;
    int dfsCount;

    public int[] dfsOrder(int start) {
        boolean[] visited = new boolean[V];
        dfsList = new int[V];
        dfsCount = 0;
        dfsCollect(start, visited);

        int[] result = new int[dfsCount];
        for (int i = 0; i < dfsCount; i++) {
            result[i] = dfsList[i];
        }
        return result;
    }

    void dfsCollect(int u, boolean[] visited) {
        visited[u] = true;
        dfsList[dfsCount] = u;
        dfsCount++;

        Node temp = adj[u];
        while (temp != null) {
            if (!visited[temp.data]) {
                dfsCollect(temp.data, visited);
            }
            temp = temp.next;
        }
    }
}