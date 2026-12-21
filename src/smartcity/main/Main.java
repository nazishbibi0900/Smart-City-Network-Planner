
package smartcity.main;

import java.io.File;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

import smartcity.graph.Graph;
import smartcity.model.Location;
import smartcity.model.Road;
import smartcity.hashing.HashTable;

import smartcity.algorithms.BFS;
import smartcity.algorithms.DFS;
import smartcity.algorithms.Kruskal;
import smartcity.algorithms.Prim;
import smartcity.algorithms.Dijkstra;
import smartcity.algorithms.FloydWarshall;

public class Main {

    static Scanner input = new Scanner(System.in);

    static Graph graph = new Graph();
    static HashTable hashTable = new HashTable();

    static BFS bfs = new BFS();
    static DFS dfs = new DFS();
    static Kruskal kruskal = new Kruskal();
    static Prim prim = new Prim();
    static Dijkstra dijkstra = new Dijkstra();
    static FloydWarshall floyd = new FloydWarshall();

    public static void main(String[] args) {

        loadCityData();

        int choice;

        do {

            System.out.println("\n======================================");
            System.out.println("    SMART CITY NETWORK PLANNER");
            System.out.println("======================================");

            System.out.println("1. Location Directory");
            System.out.println("2. City Map");
            System.out.println("3. Network Check");
            System.out.println("4. Fibre Network Planner");
            System.out.println("5. Emergency Dispatch");
            System.out.println("6. Fire Station Planner");
            System.out.println("0. Exit");

            System.out.print("\nEnter your choice: ");

            choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:
                    locationDirectory();
                    break;

                case 2:
                    cityMap();
                    break;

                case 3:
                    networkCheck();
                    break;

                case 4:
                    fibrePlanner();
                    break;

                case 5:
                    emergencyDispatch();
                    break;

                case 6:
                    fireStationPlanner();
                    break;

                case 0:
                    System.out.println("Thank you for using Smart City Network Planner!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);
    }

    // Load city data from file
    public static void loadCityData() {

        try {

            Scanner file = new Scanner(
                    new File("data/city.txt")
            );

            int locations = file.nextInt();
            int roads = file.nextInt();

            file.nextLine();

            for (int i = 0; i < locations; i++) {

                String name = file.next();
                String type = file.next();

                Location location = new Location(name, type);

                graph.addLocation(location);
                hashTable.insert(location);
            }

            for (int i = 0; i < roads; i++) {

                String from = file.next();
                String to = file.next();
                double distance = file.nextDouble();

                graph.addRoad(from, to, distance);
            }

            file.close();

            System.out.println("City data loaded successfully!");

        } catch (Exception e) {

            System.out.println("Error loading city.txt: " + e.getMessage());
        }
    }

    // MODULE 1: LOCATION DIRECTORY
    public static void locationDirectory() {

        System.out.println("\n===== LOCATION DIRECTORY =====");

        System.out.println("1. Search Location");
        System.out.println("2. Add Location");
        System.out.println("3. Delete Location from Hash Table");
        System.out.println("4. Display Hash Table");

        System.out.print("Enter choice: ");

        int choice = input.nextInt();
        input.nextLine();

        switch (choice) {

            case 1:

                System.out.print("Enter location name: ");
                String name = input.nextLine();

                Location location = hashTable.search(name);

                if (location == null) {

                    System.out.println("Location not found!");

                } else {

                    System.out.println(location);

                    int index = graph.getLocationIndex(name);

                    if (index != -1) {

                        System.out.println("Connected Roads:");

                        for (Road road :
                                graph.getAdjacencyList().get(index)) {

                            String other =
                                    road.getFrom().getName().equalsIgnoreCase(name)
                                    ? road.getTo().getName()
                                    : road.getFrom().getName();

                            System.out.println(
                                    other + " : "
                                    + road.getDistance() + " km"
                            );
                        }
                    }
                }

                break;

            case 2:

                System.out.print("Enter new location name: ");
                String newName = input.nextLine();

                System.out.print("Enter type (H/N): ");
                String type = input.nextLine();

                if (!type.equalsIgnoreCase("H")
                        && !type.equalsIgnoreCase("N")) {

                    System.out.println("Invalid type!");
                    break;
                }

                if (graph.getLocationIndex(newName) != -1) {
                    System.out.println("Location already exists!");
                    break;
                }

                Location newLocation =
                        new Location(newName, type.toUpperCase());

                graph.addLocation(newLocation);
                hashTable.insert(newLocation);

                System.out.println("Location added successfully!");

                break;

            case 3:

                System.out.print("Enter location to delete from hash table: ");
                String deleteName = input.nextLine();

                hashTable.delete(deleteName);

                System.out.println(
                        "Note: Graph synchronization will be added in the next update."
                );

                break;

            case 4:

                hashTable.displayHashTable();

                break;

            default:

                System.out.println("Invalid choice!");
        }
    }

    // MODULE 2: CITY MAP
    public static void cityMap() {

        System.out.println("\n===== CITY MAP =====");

        System.out.println("1. Display Adjacency List");
        System.out.println("2. Display Adjacency Matrix");
        System.out.println("3. Add Road");
        System.out.println("4. Remove Road");
        System.out.println("5. City Statistics");

        System.out.print("Enter choice: ");

        int choice = input.nextInt();
        input.nextLine();

        switch (choice) {

            case 1:

                graph.displayAdjacencyList();
                break;

            case 2:

                graph.displayAdjacencyMatrix();
                break;

            case 3:

                System.out.print("Enter first location: ");
                String from = input.nextLine();

                System.out.print("Enter second location: ");
                String to = input.nextLine();

                System.out.print("Enter distance: ");
                double distance = input.nextDouble();
                input.nextLine();

                graph.addRoad(from, to, distance);

                break;

            case 4:

                System.out.print("Enter first location: ");
                String source = input.nextLine();

                System.out.print("Enter second location: ");
                String destination = input.nextLine();

                graph.removeRoad(source, destination);

                break;

            case 5:

                System.out.println(
                        "Total Locations: " + graph.getLocationCount()
                );

                System.out.println(
                        "Total Roads: " + graph.getRoadCount()
                );

                graph.displayBusiestJunction();

                break;

            default:

                System.out.println("Invalid choice!");
        }
    }

    // MODULE 3: NETWORK CHECK
    public static void networkCheck() {

        System.out.println("\n===== NETWORK CHECK =====");

        System.out.println("1. BFS Traversal");
        System.out.println("2. DFS Traversal");
        System.out.println("3. Check Connected Components");
        System.out.println("4. Fewest Roads Between Locations");

        System.out.print("Enter choice: ");

        int choice = input.nextInt();
        input.nextLine();

        System.out.print("Enter starting location: ");
        String start = input.nextLine();

        switch (choice) {

            case 1:

                bfs.traverse(graph, start);
                break;

            case 2:

                dfs.traverse(graph, start);
                break;

            case 3:

                checkConnectivity();
                break;

            case 4:

                System.out.print("Enter destination: ");
                String end = input.nextLine();

                fewestRoads(start, end);
                break;

            default:

                System.out.println("Invalid choice!");
        }
    }

    // Check connected components
    public static void checkConnectivity() {

        int n = graph.getLocationCount();

        boolean[] visited = new boolean[n];

        int components = 0;

        ArrayList<Location> locations = graph.getLocations();

        ArrayList<ArrayList<Road>> adjacency =
                graph.getAdjacencyList();

        for (int i = 0; i < n; i++) {

            if (!visited[i]) {

                components++;

                Queue<Integer> queue = new LinkedList<>();

                visited[i] = true;
                queue.add(i);

                System.out.println("\nArea " + components + ":");

                while (!queue.isEmpty()) {

                    int current = queue.poll();

                    System.out.print(
                            locations.get(current).getName() + " "
                    );

                    for (Road road : adjacency.get(current)) {

                        String neighborName =
                                road.getFrom().getName().equalsIgnoreCase(
                                        locations.get(current).getName())
                                ? road.getTo().getName()
                                : road.getFrom().getName();

                        int neighbor =
                                graph.getLocationIndex(neighborName);

                        if (neighbor != -1 && !visited[neighbor]) {

                            visited[neighbor] = true;
                            queue.add(neighbor);
                        }
                    }
                }
            }
        }

        if (components == 1) {
            System.out.println("\nCity is connected.");
        } else {
            System.out.println("\nCity is disconnected.");
            System.out.println("Separate areas: " + components);
        }
    }

    // Find minimum number of roads
    public static void fewestRoads(String start, String end) {

        int source = graph.getLocationIndex(start);
        int destination = graph.getLocationIndex(end);

        if (source == -1 || destination == -1) {
            System.out.println("Location not found!");
            return;
        }

        int n = graph.getLocationCount();

        boolean[] visited = new boolean[n];
        int[] parent = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = -1;
        }

        Queue<Integer> queue = new LinkedList<>();

        visited[source] = true;
        queue.add(source);

        while (!queue.isEmpty()) {

            int current = queue.poll();

            if (current == destination) {
                break;
            }

            for (Road road : graph.getAdjacencyList().get(current)) {

                String neighborName =
                        road.getFrom().getName().equalsIgnoreCase(
                                graph.getLocations().get(current).getName())
                        ? road.getTo().getName()
                        : road.getFrom().getName();

                int neighbor = graph.getLocationIndex(neighborName);

                if (neighbor != -1 && !visited[neighbor]) {

                    visited[neighbor] = true;
                    parent[neighbor] = current;
                    queue.add(neighbor);
                }
            }
        }

        if (!visited[destination]) {
            System.out.println("No route exists!");
            return;
        }

        ArrayList<Integer> path = new ArrayList<>();

        int current = destination;

        while (current != -1) {
            path.add(current);
            current = parent[current];
        }

        System.out.println("\nFewest Roads: " + (path.size() - 1));

        for (int i = path.size() - 1; i >= 0; i--) {

            System.out.print(
                    graph.getLocations().get(path.get(i)).getName()
            );

            if (i > 0) {
                System.out.print(" -> ");
            }
        }

        System.out.println();
    }

    // MODULE 4: FIBRE NETWORK PLANNER
    public static void fibrePlanner() {

        System.out.println("\n===== FIBRE NETWORK PLANNER =====");

        System.out.println("1. Kruskal Algorithm");
        System.out.println("2. Prim Algorithm");

        System.out.print("Enter choice: ");

        int choice = input.nextInt();
        input.nextLine();

        if (choice == 1) {

            kruskal.findMST(graph);

        } else if (choice == 2) {

            System.out.print("Enter central office location: ");

            String start = input.nextLine();

            prim.findMST(graph, start);

        } else {

            System.out.println("Invalid choice!");
        }
    }

    // MODULE 5: EMERGENCY DISPATCH
    public static void emergencyDispatch() {

        System.out.println("\n===== EMERGENCY DISPATCH =====");

        System.out.print("Enter emergency location: ");

        String emergency = input.nextLine();

        dijkstra.findNearestHospital(graph, emergency);

        System.out.print("\nDo you want to close a road? (yes/no): ");

        String answer = input.nextLine();

        if (answer.equalsIgnoreCase("yes")) {

            System.out.print("Enter first location: ");
            String from = input.nextLine();

            System.out.print("Enter second location: ");
            String to = input.nextLine();

            int i = graph.getLocationIndex(from);
            int j = graph.getLocationIndex(to);

            if (i == -1 || j == -1) {
                System.out.println("Location not found!");
                return;
            }

            double oldDistance =
                    graph.getAdjacencyMatrix()[i][j];

            if (oldDistance == Double.POSITIVE_INFINITY) {
                System.out.println("Road does not exist!");
                return;
            }

            graph.removeRoad(from, to);

            System.out.println("\nNew emergency route:");

            dijkstra.findNearestHospital(graph, emergency);

            graph.addRoad(from, to, oldDistance);

            System.out.println("\nRoad restored successfully.");
        }
    }

    // MODULE 6: FIRE STATION PLANNER
    public static void fireStationPlanner() {

        System.out.println("\n===== FIRE STATION PLANNER =====");

        floyd.calculate(graph);

        floyd.displayDistanceTable();

        System.out.print("\nEnter starting location: ");

        String from = input.nextLine();

        System.out.print("Enter destination location: ");

        String to = input.nextLine();

        floyd.displayShortestPath(from, to);

        floyd.recommendFireStation();
    }
}
