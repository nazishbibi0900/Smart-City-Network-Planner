
package smartcity.algorithms;

import java.util.Arrays;
import java.util.Collections;
import java.util.PriorityQueue;
import java.util.List;
import java.util.ArrayList;

import smartcity.graph.Graph;
import smartcity.model.Location;
import smartcity.model.Road;

public class Dijkstra {

    public static void findShortestPath(
            Graph graph, String start, String destination) {

        int size = graph.getLocationCount();

        int startIndex = graph.getLocationIndex(start);
        int destinationIndex = graph.getLocationIndex(destination);

        if (startIndex == -1 || destinationIndex == -1) {
            System.out.println("Location not found!");
            return;
        }

        double[] distance = new double[size];
        int[] previous = new int[size];

        Arrays.fill(distance, Double.POSITIVE_INFINITY);
        Arrays.fill(previous, -1);

        distance[startIndex] = 0;

        PriorityQueue<int[]> queue = new PriorityQueue<>(
            (a, b) -> Double.compare(
                distance[a[0]], distance[b[0]])
        );

        queue.add(new int[]{startIndex});

        List<Location> locations = graph.getLocations();
        List<List<Road>> adjacencyList = graph.getAdjacencyList();

        while (!queue.isEmpty()) {

            int current = queue.poll()[0];

            if (current == destinationIndex) {
                break;
            }

            String currentName = locations.get(current).getName();

            for (Road road : adjacencyList.get(current)) {

                String neighborName;

                if (road.getFrom().equals(currentName)) {
                    neighborName = road.getTo();
                } else {
                    neighborName = road.getFrom();
                }

                int neighbor = graph.getLocationIndex(neighborName);

                double newDistance =
                    distance[current] + road.getDistance();

                if (newDistance < distance[neighbor]) {

                    distance[neighbor] = newDistance;
                    previous[neighbor] = current;

                    queue.add(new int[]{neighbor});
                }
            }
        }

        if (distance[destinationIndex] ==
                Double.POSITIVE_INFINITY) {

            System.out.println("No route found!");
            return;
        }

        List<String> path = new ArrayList<>();

        int current = destinationIndex;

        while (current != -1) {
            path.add(locations.get(current).getName());
            current = previous[current];
        }

        Collections.reverse(path);

        System.out.println("\n--- DIJKSTRA SHORTEST PATH ---");
        System.out.println("Starting Location: " + start);
        System.out.println("Destination: " + destination);
        System.out.println("Shortest Route: " + path);
        System.out.println("Total Distance: "
                + distance[destinationIndex]);
    }
}
