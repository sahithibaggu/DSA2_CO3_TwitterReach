import java.util.*;

public class TwitterReach {

    static void bfsReach(ArrayList<ArrayList<Integer>> graph,
                         int source, int maxDepth) {

        Queue<Integer> queue = new LinkedList<>();
        boolean[] visited = new boolean[graph.size()];
        int[] level = new int[graph.size()];

        visited[source] = true;
        queue.add(source);

        System.out.println("Users reachable from User " + source +
                           " within depth " + maxDepth + ":");

        while (!queue.isEmpty()) {

            int current = queue.poll();

            System.out.println("User " + current +
                               " (Level " + level[current] + ")");

            if (level[current] == maxDepth)
                continue;

            for (int neighbor : graph.get(current)) {

                if (!visited[neighbor]) {

                    visited[neighbor] = true;
                    level[neighbor] = level[current] + 1;
                    queue.add(neighbor);
                }
            }
        }
    }

    public static void main(String[] args) {

        int users = 8;

        ArrayList<ArrayList<Integer>> graph =
                new ArrayList<>();

        for (int i = 0; i < users; i++) {
            graph.add(new ArrayList<>());
        }

        // Follower connections
        graph.get(0).add(1);
        graph.get(0).add(2);

        graph.get(1).add(3);
        graph.get(1).add(4);

        graph.get(2).add(5);

        graph.get(3).add(6);

        graph.get(4).add(7);

        int sourceUser = 0;
        int depthLimit = 2;

        bfsReach(graph, sourceUser, depthLimit);
    }
}