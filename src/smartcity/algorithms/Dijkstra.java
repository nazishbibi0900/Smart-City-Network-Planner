
package smartcity.algorithms;

import java.util.Arrays;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.PriorityQueue;

import smartcity.graph.Graph;
import smartcity.model.Location;
import smartcity.model.Road;

public class Dijkstra {

    private static class Node {
        int index;
        double distance;

        Node(int index, double distance) {
            this.index = index;
            this.distance = distance;
        }
    }

    private static class PathResult {
        double[] distances;
        int[] previous;

        PathResult(double[] distances, int[] previous) {
            this.distances = distances;
            this.previous = previous;
        }
    }

    private static PathResult calculatePaths(
            Graph graph, String start) {

        int size = graph.getLocationCount();
        int startIndex = graph.getLocationIndex(start);

        if (startIndex == -1) {
            return null;
        }

        double[] distance = new double[size];
        int[] previous = new int[size];

        Arrays.fill(distance, Double.POSITIVE_INFINITY);
        Arrays.fill(previous, -1);

        distance[startIndex] = 0;

        PriorityQueue<Node> queue = new PriorityQueue<>(
            (a, b) -> Double.compare(a.distance, b.distance)
        );

        queue.add(new Node(startIndex, 0));

        List<Location> locations = graph.getLocations();
        List<List<Road>> adjacencyList =
                new ArrayList<>(graph.getAdjacencyList());

        while (!queue.isEmpty()) {

            Node node = queue.poll();
            int current = node.index;

            if (node.distance > distance[current]) {
                continue;
            }

            String currentName =
                    locations.get(current).getName();

            for (Road road : adjacencyList.get(current)) {

                String from = road.getFrom().getName();
                String to = road.getTo().getName();

                String neighborName;

                if (from.equalsIgnoreCase(currentName)) {
                    neighborName = to;
                } else if (to.equalsIgnoreCase(currentName)) {
                    neighborName = from;
                } else {
                    continue;
                }

                int neighbor =
                        graph.getLocationIndex(neighborName);

                if (neighbor == -1) {
                    continue;
                }

                double newDistance =
                        distance[current] + road.getDistance();

                if (newDistance < distance[neighbor]) {

                    distance[neighbor] = newDistance;
                    previous[neighbor] = current;

                    queue.add(new Node(
                            neighbor, newDistance));
                }
            }
        }

        return new PathResult(distance, previous);
    }

    private static void printPath(
            List<Location> locations,
            PathResult result,
            int destination) {

        List<String> path = new ArrayList<>();

        int current = destination;

        while (current != -1) {
            path.add(locations.get(current).getName());
            current = result.previous[current];
        }

        Collections.reverse(path);

        System.out.println(
                "Route: " + String.join(" -> ", path));

        System.out.printf(
                "Total Distance: %.2f km%n",
                result.distances[destination]);
    }

    public static void findShortestPath(
            Graph graph, String start, String destination) {

        int destinationIndex =
                graph.getLocationIndex(destination);

        if (graph.getLocationIndex(start) == -1
                || destinationIndex == -1) {

            System.out.println("Invalid location name!");
            return;
        }

        PathResult result = calculatePaths(graph, start);

        if (result == null ||
                result.distances[destinationIndex]
                == Double.POSITIVE_INFINITY) {

            System.out.println("No route available!");
            return;
        }

        System.out.println("\n===== SHORTEST PATH =====");
        System.out.println("Starting Location: " + start);
        System.out.println("Destination: " + destination);

        printPath(
                graph.getLocations(),
                result,
                destinationIndex);
    }

    public void findNearestHospital(
            Graph graph, String emergency) {

        if (graph.getLocationIndex(emergency) == -1) {
            System.out.println("Invalid emergency location!");
            return;
        }

        PathResult result = calculatePaths(graph, emergency);

        if (result == null) {
            System.out.println("Unable to calculate route!");
            return;
        }

        List<Location> locations = graph.getLocations();

        int nearestHospital = -1;
        double minimumDistance = Double.POSITIVE_INFINITY;

        for (int i = 0; i < locations.size(); i++) {

            if (locations.get(i).isHospital()
                    && result.distances[i] < minimumDistance) {

                minimumDistance = result.distances[i];
                nearestHospital = i;
            }
        }

        System.out.println("\n===== NEAREST HOSPITAL =====");

        if (nearestHospital == -1) {
            System.out.println(
                    "No reachable hospital found!");
            return;
        }

        System.out.println(
                "Emergency Location: " + emergency);

        System.out.println(
                "Nearest Hospital: "
                + locations.get(nearestHospital).getName());

        printPath(locations, result, nearestHospital);
    }
}
