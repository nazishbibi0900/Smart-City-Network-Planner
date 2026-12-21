
package smartcity.main;

import java.util.Scanner;
import java.util.List;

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

        System.out.println("===== SMART CITY NETWORK PLANNER =====");
        System.out.println("Make sure city data is loaded before using the planner.");

        int choice;

        do {
            System.out.println("\n===== SMART CITY NETWORK PLANNER =====");
            System.out.println("1. Location Directory");
            System.out.println("2. City Map");
            System.out.println("3. Network Check");
            System.out.println("4. Fibre Network Planner");
            System.out.println("5. Emergency Dispatch");
            System.out.println("6. Fire Station Planner");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            choice = readInt();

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
                    System.out.println("Program closed.");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);
    }

    // Safe integer input
    static int readInt() {
        while (!input.hasNextInt()) {
            System.out.print("Enter a valid number: ");
            input.nextLine();
        }
        int value = input.nextInt();
        input.nextLine();
        return value;
    }

    // Load city data manually if it is not already loaded
    static void loadCityData() {
        System.out.println("Locations currently loaded: "
                + graph.getLocationCount());
        System.out.println("Roads currently loaded: "
                + graph.getRoadCount());
    }

    // 1. Location Directory
    static void locationDirectory() {

        int choice;

        do {
            System.out.println("\n===== LOCATION DIRECTORY =====");
            System.out.println("1. Display all locations");
            System.out.println("2. Search location");
            System.out.println("3. Add location");
            System.out.println("4. Delete location from directory");
            System.out.println("5. Display hash table");
            System.out.println("0. Back");
            System.out.print("Enter choice: ");

            choice = readInt();

            switch (choice) {
                case 1:
                    for (Location location : graph.getLocations()) {
                        System.out.println(location);
                    }
                    break;

                case 2:
                    System.out.print("Enter location name: ");
                    String searchName = input.nextLine();

                    Location found = hashTable.search(searchName);

                    if (found != null) {
                        System.out.println(found);
                    } else {
                        System.out.println("Location not found in hash table.");
                    }
                    break;

                case 3:
                    System.out.print("Enter location name: ");
                    String name = input.nextLine();

                    System.out.print("Enter type (H = Hospital, F = Fire Station, N = Normal): ");
                    String type = input.nextLine();

                    Location newLocation = new Location(name, type);

                    graph.addLocation(newLocation);
                    hashTable.insert(newLocation);

                    System.out.println("Location added.");
                    break;

                case 4:
                    System.out.print("Enter location name to delete from directory: ");
                    String deleteName = input.nextLine();

                    hashTable.delete(deleteName);
                    System.out.println("Delete request completed in hash table.");
                    break;

                case 5:
                    hashTable.displayHashTable();
                    break;

                case 0:
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 0);
    }

    // 2. City Map
    static void cityMap() {

        System.out.println("\n===== CITY MAP =====");

        System.out.println("\nAdjacency List:");
        graph.displayAdjacencyList();

        System.out.println("\nAdjacency Matrix:");
        graph.displayAdjacencyMatrix();

        System.out.println("\nTotal Locations: " + graph.getLocationCount());
        System.out.println("Total Roads: " + graph.getRoadCount());

        System.out.print("\nEnter starting location for BFS and DFS: ");
        String start = input.nextLine();

        if (graph.getLocationIndex(start) == -1) {
            System.out.println("Location not found.");
            return;
        }

        System.out.println("\nBFS Traversal:");
        bfs.traverse(graph, start);

        System.out.println("\nDFS Traversal:");
        dfs.traverse(graph, start);
    }

    // 3. Network Check
    static void networkCheck() {

        System.out.println("\n===== NETWORK CHECK =====");

        if (graph.getLocationCount() == 0) {
            System.out.println("No city locations loaded.");
            return;
        }

        graph.displayBusiestJunction();

        System.out.print("\nEnter source location: ");
        String source = input.nextLine();

        System.out.print("Enter destination location: ");
        String destination = input.nextLine();

        if (graph.getLocationIndex(source) == -1 ||
                graph.getLocationIndex(destination) == -1) {
            System.out.println("Invalid location name.");
            return;
        }

        System.out.println("\nShortest route using Dijkstra:");
        Dijkstra.findShortestPath(graph, source, destination);

        System.out.println("\nAll-pairs shortest distances using Floyd-Warshall:");
        floyd.calculate(graph);
        floyd.displayDistanceTable();

        System.out.println("\nShortest path using Floyd-Warshall:");
        floyd.displayShortestPath(source, destination);
    }

    // 4. Fibre Network Planner
    static void fibrePlanner() {

        System.out.println("\n===== FIBRE NETWORK PLANNER =====");

        if (graph.getLocationCount() == 0) {
            System.out.println("No locations available.");
            return;
        }

        System.out.println("\nMinimum Spanning Tree using Kruskal:");
        kruskal.findMST(graph);

        System.out.print("\nEnter starting location for Prim: ");
        String start = input.nextLine();

        if (graph.getLocationIndex(start) == -1) {
            System.out.println("Location not found.");
            return;
        }

        System.out.println("\nMinimum Spanning Tree using Prim:");
        prim.findMST(graph, start);
    }

    // 5. Emergency Dispatch
    static void emergencyDispatch() {

        System.out.println("\n===== EMERGENCY DISPATCH =====");

        System.out.print("Enter emergency location: ");
        String emergency = input.nextLine();

        if (graph.getLocationIndex(emergency) == -1) {
            System.out.println("Location not found.");
            return;
        }

        System.out.println("\nNearest hospital:");
        dijkstra.findNearestHospital(graph, emergency);

        System.out.print("\nDo you want to temporarily close a road? (yes/no): ");
        String answer = input.nextLine();

        if (answer.equalsIgnoreCase("yes")) {

            System.out.print("Enter first location: ");
            String from = input.nextLine();

            System.out.print("Enter second location: ");
            String to = input.nextLine();

            if (graph.getLocationIndex(from) == -1 ||
                    graph.getLocationIndex(to) == -1) {
                System.out.println("Invalid location.");
                return;
            }

            double oldDistance =
                    graph.getAdjacencyMatrix()
                    [graph.getLocationIndex(from)]
                    [graph.getLocationIndex(to)];

            if (oldDistance <= 0) {
                System.out.println("No road exists between these locations.");
                return;
            }

            graph.removeRoad(from, to);

            System.out.println("\nAfter temporarily closing the road:");
            dijkstra.findNearestHospital(graph, emergency);

            graph.addRoad(from, to, oldDistance);

            System.out.println("Road restored successfully.");
        }
    }

    // 6. Fire Station Planner
    static void fireStationPlanner() {

        System.out.println("\n===== FIRE STATION PLANNER =====");

        List<Location> locations = graph.getLocations();

        boolean found = false;

        for (Location location : locations) {

            if (location.getType().equalsIgnoreCase("F") ||
                    location.getType().equalsIgnoreCase("Fire Station")) {

                found = true;

                System.out.println("\nFire Station: " + location.getName());

                for (Location target : locations) {

                    if (!target.getName().equalsIgnoreCase(location.getName())) {

                        System.out.println("\nRoute to " + target.getName() + ":");

                        Dijkstra.findShortestPath(
                                graph,
                                location.getName(),
                                target.getName()
                        );
                    }
                }
            }
        }

        if (!found) {
            System.out.println("No fire station found in the loaded locations.");
        }
    }
}
