
package smartcity.algorithms;

import java.util.ArrayList;

import smartcity.graph.Graph;
import smartcity.model.Location;
import smartcity.model.Road;

public class DFS {

    private boolean[] visited;

    private ArrayList<Location> locations;

    private ArrayList<ArrayList<Road>> adjacencyList;

    public void traverse(Graph graph, String startLocation) {

        int start = graph.getLocationIndex(startLocation);

        if (start == -1) {
            System.out.println("Starting location not found!");
            return;
        }

        locations = graph.getLocations();

        adjacencyList = graph.getAdjacencyList();

        visited = new boolean[locations.size()];

        System.out.println("\n========== DFS TRAVERSAL ==========");

        dfsVisit(start);

        System.out.println("END");
    }

    private void dfsVisit(int current) {

        visited[current] = true;

        System.out.print(locations.get(current).getName() + " -> ");

        for (Road road : adjacencyList.get(current)) {

            String neighborName =
                    road.getFrom().getName().equalsIgnoreCase(
                            locations.get(current).getName())
                            ? road.getTo().getName()
                            : road.getFrom().getName();

            int neighbor = -1;

            for (int i = 0; i < locations.size(); i++) {

                if (locations.get(i).getName()
                        .equalsIgnoreCase(neighborName)) {

                    neighbor = i;
                    break;
                }
            }

            if (neighbor != -1 && !visited[neighbor]) {

                dfsVisit(neighbor);
            }
        }
    }
}
