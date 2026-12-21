
package smartcity.algorithms;

import java.util.ArrayList;

import smartcity.graph.Graph;
import smartcity.model.Location;

public class FloydWarshall {

    private double[][] distance;
    private int[][] next;
    private ArrayList<Location> locations;

    public void calculate(Graph graph) {

        locations = graph.getLocations();

        int n = graph.getLocationCount();

        distance = new double[n][n];
        next = new int[n][n];

        double[][] matrix = graph.getAdjacencyMatrix();

        // Initialize matrices
        for (int i = 0; i < n; i++) {

            for (int j = 0; j < n; j++) {

                distance[i][j] = matrix[i][j];

                if (i == j) {
                    distance[i][j] = 0;
                    next[i][j] = j;
                }
                else if (matrix[i][j] != Double.POSITIVE_INFINITY) {
                    next[i][j] = j;
                }
                else {
                    next[i][j] = -1;
                }
            }
        }

        // Floyd-Warshall Algorithm
        for (int k = 0; k < n; k++) {

            for (int i = 0; i < n; i++) {

                for (int j = 0; j < n; j++) {

                    if (distance[i][k] != Double.POSITIVE_INFINITY
                            && distance[k][j] != Double.POSITIVE_INFINITY) {

                        double newDistance =
                                distance[i][k] + distance[k][j];

                        if (newDistance < distance[i][j]) {

                            distance[i][j] = newDistance;

                            next[i][j] = next[i][k];
                        }
                    }
                }
            }
        }

        System.out.println("\nFloyd-Warshall completed!");
    }

    // Display shortest distance table
    public void displayDistanceTable() {

        System.out.println("\n===== SHORTEST DISTANCE TABLE =====");

        System.out.printf("%-20s", "");

        for (Location location : locations) {
            System.out.printf("%-15s", location.getName());
        }

        System.out.println();

        for (int i = 0; i < locations.size(); i++) {

            System.out.printf("%-20s", locations.get(i).getName());

            for (int j = 0; j < locations.size(); j++) {

                if (distance[i][j] == Double.POSITIVE_INFINITY) {
                    System.out.printf("%-15s", "INF");
                }
                else {
                    System.out.printf("%-15.1f", distance[i][j]);
                }
            }

            System.out.println();
        }
    }

    // Display shortest path
    public void displayShortestPath(String from, String to) {

        int source = -1;
        int destination = -1;

        for (int i = 0; i < locations.size(); i++) {

            if (locations.get(i).getName().equalsIgnoreCase(from)) {
                source = i;
            }

            if (locations.get(i).getName().equalsIgnoreCase(to)) {
                destination = i;
            }
        }

        if (source == -1 || destination == -1) {
            System.out.println("Location not found!");
            return;
        }

        if (next[source][destination] == -1) {
            System.out.println("No path exists!");
            return;
        }

        System.out.println("\n===== SHORTEST PATH =====");

        int current = source;

        System.out.print(locations.get(current).getName());

        while (current != destination) {

            current = next[current][destination];

            if (current == -1) {
                System.out.println("\nNo path exists!");
                return;
            }

            System.out.print(" -> " + locations.get(current).getName());
        }

        System.out.println();

        System.out.println(
                "Total Distance: " + distance[source][destination] + " km"
        );
    }

    // Recommend best fire station location
    public void recommendFireStation() {

        double bestDistance = Double.POSITIVE_INFINITY;
        int bestLocation = -1;

        for (int i = 0; i < locations.size(); i++) {

            double farthest = 0;

            for (int j = 0; j < locations.size(); j++) {

                if (distance[i][j] == Double.POSITIVE_INFINITY) {
                    farthest = Double.POSITIVE_INFINITY;
                    break;
                }

                if (distance[i][j] > farthest) {
                    farthest = distance[i][j];
                }
            }

            if (farthest < bestDistance) {

                bestDistance = farthest;
                bestLocation = i;
            }
        }

        System.out.println("\n===== FIRE STATION RECOMMENDATION =====");

        if (bestLocation == -1
                || bestDistance == Double.POSITIVE_INFINITY) {

            System.out.println("City is disconnected.");
        }
        else {

            System.out.println(
                    "Recommended Location: "
                    + locations.get(bestLocation).getName()
            );

            System.out.println(
                    "Maximum Distance: " + bestDistance + " km"
            );
        }
    }
}
