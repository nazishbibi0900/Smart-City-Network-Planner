

package smartcity.algorithms;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

import smartcity.graph.Graph;
import smartcity.model.Location;
import smartcity.model.Road;

public class BFS {

    public void traverse(Graph graph, String startLocation) {

        int start = graph.getLocationIndex(startLocation);

        if (start == -1) {
            System.out.println("Starting location not found!");
            return;
        }

        ArrayList<Location> locations = graph.getLocations();

        ArrayList<ArrayList<Road>> adjacencyList =
                graph.getAdjacencyList();

        boolean[] visited = new boolean[locations.size()];

        Queue<Integer> queue = new LinkedList<>();

        visited[start] = true;
        queue.add(start);

        System.out.println("\n========== BFS TRAVERSAL ==========");

        while (!queue.isEmpty()) {

            int current = queue.poll();

            System.out.print(
                    locations.get(current).getName() + " -> "
            );

            for (Road road : adjacencyList.get(current)) {

                String neighborName =
                        road.getFrom().getName().equalsIgnoreCase(
                                locations.get(current).getName())
                                ? road.getTo().getName()
                                : road.getFrom().getName();

                int neighbor =
                        graph.getLocationIndex(neighborName);

                if (!visited[neighbor]) {

                    visited[neighbor] = true;

                    queue.add(neighbor);
                }
            }
        }

        System.out.println("END");
    }
}
