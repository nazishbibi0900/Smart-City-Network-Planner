

package smartcity.graph;

import java.util.ArrayList;
import java.util.List;

import smartcity.model.Location;
import smartcity.model.Road;

public class Graph {

    private ArrayList<Location> locations;

    // Adjacency List
    private ArrayList<ArrayList<Road>> adjacencyList;

    // Adjacency Matrix
    private double[][] adjacencyMatrix;

    public Graph() {

        locations = new ArrayList<>();
        adjacencyList = new ArrayList<>();
        adjacencyMatrix = new double[0][0];

    }

    // Add new location
    public void addLocation(Location location) {

        if (getLocationIndex(location.getName()) != -1) {
            System.out.println("Location already exists!");
            return;
        }

        locations.add(location);
        adjacencyList.add(new ArrayList<>());

        updateMatrix();

    }

    // Find location index
    public int getLocationIndex(String name) {

        for (int i = 0; i < locations.size(); i++) {

            if (locations.get(i).getName()
                    .equalsIgnoreCase(name)) {

                return i;
            }
        }

        return -1;
    }

    // Get location by name
    public Location getLocation(String name) {

        int index = getLocationIndex(name);

        if (index == -1) {
            return null;
        }

        return locations.get(index);
    }

    // Add two-way road
    public void addRoad(String from, String to, double distance) {

        int i = getLocationIndex(from);
        int j = getLocationIndex(to);

        if (i == -1 || j == -1) {
            System.out.println("Location not found!");
            return;
        }

        if (i == j || distance <= 0) {
            System.out.println("Invalid road!");
            return;
        }

        if (adjacencyMatrix[i][j] != Double.POSITIVE_INFINITY) {
            System.out.println("Road already exists!");
            return;
        }

        Road road = new Road(
                locations.get(i),
                locations.get(j),
                distance
        );

        adjacencyList.get(i).add(road);
        adjacencyList.get(j).add(road);

        adjacencyMatrix[i][j] = distance;
        adjacencyMatrix[j][i] = distance;

    }

    // Remove road
    public void removeRoad(String from, String to) {

        int i = getLocationIndex(from);
        int j = getLocationIndex(to);

        if (i == -1 || j == -1) {
            System.out.println("Location not found!");
            return;
        }

        if (adjacencyMatrix[i][j] == Double.POSITIVE_INFINITY) {
            System.out.println("Road does not exist!");
            return;
        }

        adjacencyList.get(i).removeIf(
                road -> connects(road, from, to)
        );

        adjacencyList.get(j).removeIf(
                road -> connects(road, from, to)
        );

        adjacencyMatrix[i][j] = Double.POSITIVE_INFINITY;
        adjacencyMatrix[j][i] = Double.POSITIVE_INFINITY;

    }

    // Check road connection
    private boolean connects(Road road, String from, String to) {

        String a = road.getFrom().getName();
        String b = road.getTo().getName();

        return (a.equalsIgnoreCase(from)
                && b.equalsIgnoreCase(to))
                || (a.equalsIgnoreCase(to)
                && b.equalsIgnoreCase(from));
    }

    // Update adjacency matrix
    private void updateMatrix() {

        int n = locations.size();

        double[][] newMatrix = new double[n][n];

        for (int i = 0; i < n; i++) {

            for (int j = 0; j < n; j++) {

                newMatrix[i][j] =
                        (i == j) ? 0 : Double.POSITIVE_INFINITY;

            }
        }

        for (int i = 0; i < n; i++) {

            for (Road road : adjacencyList.get(i)) {

                int j = getLocationIndex(
                        road.getFrom().getName().equalsIgnoreCase(
                                locations.get(i).getName())
                                ? road.getTo().getName()
                                : road.getFrom().getName()
                );

                newMatrix[i][j] = road.getDistance();

            }
        }

        adjacencyMatrix = newMatrix;

    }

    // Display adjacency list
    public void displayAdjacencyList() {

        System.out.println("\n--- ADJACENCY LIST ---");

        for (int i = 0; i < locations.size(); i++) {

            System.out.print(locations.get(i).getName() + " -> ");

            for (Road road : adjacencyList.get(i)) {

                String other =
                        road.getFrom().getName().equalsIgnoreCase(
                                locations.get(i).getName())
                                ? road.getTo().getName()
                                : road.getFrom().getName();

                System.out.print(
                        other + "(" + road.getDistance() + " km)  "
                );

            }

            System.out.println();
        }
    }

    // Display adjacency matrix
    public void displayAdjacencyMatrix() {

        System.out.println("\n--- ADJACENCY MATRIX ---");

        System.out.printf("%-20s", "");

        for (Location location : locations) {
            System.out.printf("%-15s", location.getName());
        }

        System.out.println();

        for (int i = 0; i < locations.size(); i++) {

            System.out.printf("%-20s", locations.get(i).getName());

            for (int j = 0; j < locations.size(); j++) {

                if (adjacencyMatrix[i][j] == Double.POSITIVE_INFINITY) {
                    System.out.printf("%-15s", "INF");
                } else {
                    System.out.printf("%-15.1f", adjacencyMatrix[i][j]);
                }

            }

            System.out.println();
        }
    }

    // Total locations
    public int getLocationCount() {
        return locations.size();
    }

    // Total roads
    public int getRoadCount() {

        int count = 0;

        for (ArrayList<Road> roads : adjacencyList) {
            count += roads.size();
        }

        return count / 2;
    }

    // Find busiest junction
    public void displayBusiestJunction() {

        if (locations.isEmpty()) {
            System.out.println("No locations available.");
            return;
        }

        int max = -1;
        int busiestIndex = -1;

        for (int i = 0; i < locations.size(); i++) {

            int degree = adjacencyList.get(i).size();

            if (degree > max) {
                max = degree;
                busiestIndex = i;
            }
        }

        System.out.println("\nBusiest Junction: "
                + locations.get(busiestIndex).getName());

        System.out.println("Connected Roads: " + max);

    }

    // Getters for algorithms
    public ArrayList<Location> getLocations() {
        return locations;
    }

    public ArrayList<ArrayList<Road>> getAdjacencyList() {
        return adjacencyList;
    }

    public double[][] getAdjacencyMatrix() {
        return adjacencyMatrix;
    }

    // Get all unique roads
    public List<Road> getAllRoads() {

        ArrayList<Road> roads = new ArrayList<>();

        for (int i = 0; i < locations.size(); i++) {

            for (Road road : adjacencyList.get(i)) {

                if (getLocationIndex(road.getFrom().getName()) == i) {
                    roads.add(road);
                }
            }
        }

        return roads;
    }

}
