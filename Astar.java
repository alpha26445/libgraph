import java.util.*;

class Node {
    int vertex, cost;

    Node(int vertex, int cost) {
        this.vertex = vertex;
        this.cost = cost;
    }
}

public class Astar {

    static int heuristic(int node, int goal) {
        return Math.abs(goal - node); // simple heuristic
    }

    public static void aStar(int graph[][], int start, int goal) {

        int n = graph.length;

        PriorityQueue<Node> pq = new PriorityQueue<>(
            (a, b) -> a.cost - b.cost
        );

        boolean visited[] = new boolean[n];

        pq.add(new Node(start, 0));

        while (!pq.isEmpty()) {

            Node current = pq.poll();

            int u = current.vertex;

            if (u == goal) {
                System.out.println("Goal reached: " + goal);
                return;
            }

            if (visited[u])
                continue;

            visited[u] = true;

            for (int v = 0; v < n; v++) {

                if (graph[u][v] != 0 && !visited[v]) {

                    int g = graph[u][v];
                    int h = heuristic(v, goal);

                    int f = g + h;

                    pq.add(new Node(v, f));
                }
            }
        }
    }

    public static void main(String[] args) {

        int graph[][] = {
            {0, 1, 4, 0},
            {1, 0, 2, 5},
            {4, 2, 0, 1},
            {0, 5, 1, 0}
        };

        int start = 0;
        int goal = 3;

        aStar(graph, start, goal);
    }
}