
package smartcity.algorithms;

import java.util.ArrayList;

import smartcity.graph.Graph;
import smartcity.model.Location;
import smartcity.model.Road;

public class Prim {

    public void findMST(Graph graph, String startLocation) {

        int n = graph.getLocationCount();

        if (n == 0) {
            System.out.println("City has no locations.");
            return;
        }

        int start = graph.getLocationIndex(startLocation);

        if (start == -1) {
            System.out.println("Starting location not found!");
            return;
        }

        boolean[] visited = new boolean[n];

        MinHeap heap = new MinHeap(n);

        double[] key = new double[n];

        int[] parent = new int[n];

        for (int i = 0; i < n; i++) {
            key[i] = Double.POSITIVE_INFINITY;
            parent[i] = -1;
        }

        key[start] = 0;

        heap.insert(start, 0);

        double totalDistance = 0;
        int selectedRoads = 0;

        ArrayList<Location> locations = graph.getLocations();

        ArrayList<ArrayList<Road>> adjacencyList =
                graph.getAdjacencyList();

        System.out.println("\n===== PRIM'S MINIMUM SPANNING TREE =====");

        while (!heap.isEmpty()) {

            int current = heap.extractMin();

            if (visited[current]) {
                continue;
            }

            visited[current] = true;

            if (parent[current] != -1) {

                System.out.println(
                    locations.get(parent[current]).getName()
                    + " <-> "
                    + locations.get(current).getName()
                    + " : " + key[current] + " km"
                );

                totalDistance += key[current];
                selectedRoads++;
            }

            for (Road road : adjacencyList.get(current)) {

                String neighborName =
                    road.getFrom().getName().equalsIgnoreCase(
                        locations.get(current).getName())
                    ? road.getTo().getName()
                    : road.getFrom().getName();

                int neighbor =
                    graph.getLocationIndex(neighborName);

                if (!visited[neighbor]
                        && road.getDistance() < key[neighbor]) {

                    key[neighbor] = road.getDistance();

                    parent[neighbor] = current;

                    heap.insert(neighbor, key[neighbor]);
                }
            }
        }

        System.out.println("\n===== MST RESULT =====");

        if (selectedRoads == n - 1) {

            System.out.println(
                "Total Cable Length: "
                + totalDistance + " km"
            );

            System.out.println(
                "Selected Roads: " + selectedRoads
            );

        } else {

            System.out.println(
                "MST cannot be completed. "
                + "City graph is disconnected."
            );
        }
    }
}
