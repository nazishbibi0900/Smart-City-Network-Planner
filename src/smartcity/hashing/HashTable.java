
package smartcity.hashing;

import java.util.LinkedList;

import smartcity.model.Location;

public class HashTable {

    private static final int SIZE = 20;

    private LinkedList<Location>[] table;

    private int collisions = 0;

    private int totalEntries = 0;

    @SuppressWarnings("unchecked")
    public HashTable() {

        table = new LinkedList[SIZE];

        for (int i = 0; i < SIZE; i++) {
            table[i] = new LinkedList<>();
        }
    }

    // Custom hash function
    private int hashFunction(String key) {

        int hash = 0;

        for (int i = 0; i < key.length(); i++) {

            hash = (hash * 31 + key.charAt(i)) % SIZE;

        }

        return Math.abs(hash);
    }

    // Add location
    public void insert(Location location) {

        int index = hashFunction(location.getName());

        LinkedList<Location> bucket = table[index];

        for (Location existing : bucket) {

            if (existing.getName().equalsIgnoreCase(
                    location.getName())) {

                System.out.println("Location already exists!");
                return;
            }
        }

        if (!bucket.isEmpty()) {
            collisions++;
        }

        bucket.add(location);

        totalEntries++;

        System.out.println("Location added successfully!");
    }

    // Search location
    public Location search(String name) {

        int index = hashFunction(name);

        for (Location location : table[index]) {

            if (location.getName().equalsIgnoreCase(name)) {
                return location;
            }
        }

        return null;
    }

    // Delete location
    public void delete(String name) {

        int index = hashFunction(name);

        boolean removed = table[index].removeIf(
                location -> location.getName().equalsIgnoreCase(name)
        );

        if (removed) {

            totalEntries--;

            System.out.println("Location deleted successfully!");

        } else {

            System.out.println("Location not found!");
        }
    }

    // Display hash table
    public void displayHashTable() {

        System.out.println("\n========== HASH TABLE ==========");

        for (int i = 0; i < SIZE; i++) {

            System.out.print("Bucket " + i + " : ");

            if (table[i].isEmpty()) {

                System.out.println("Empty");

            } else {

                for (Location location : table[i]) {

                    System.out.print(location.getName() + " -> ");
                }

                System.out.println("NULL");
            }
        }

        System.out.println("\nTotal Entries: " + totalEntries);

        System.out.println("Total Collisions: " + collisions);

        double loadFactor = (double) totalEntries / SIZE;

        System.out.println("Load Factor: " + loadFactor);

    }

}
