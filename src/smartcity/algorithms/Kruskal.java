
package smartcity.algorithms;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

import smartcity.graph.Graph;
import smartcity.model.Road;

public class Kruskal {

    public void findMST(Graph graph) {

        int n = graph.getLocationCount();

        if (n == 0) {
            System.out.println("City has no locations.");
            return;
        }

        ArrayList<Road> roads = graph.getAllRoads();

        // Sort roads by distance
        Collections.sort(roads, new Comparator<Road>() {
            @Override
            public int compare(Road r1, Road r2) {
                return Double.compare(
                    r1.getDistance(),
                    r2.getDistance()
                );
            }
        });

        // Create our own Disjoint Set
        DisjointSet ds = new DisjointSet(n);

        double totalDistance = 0;
        int acceptedRoads = 0;

        System.out.println("\n===== KRUSKAL'S MINIMUM SPANNING TREE =====");

        for (Road road : roads) {

            int from = graph.getLocationIndex(
                road.getFrom().getName()
            );

            int to = graph.getLocationIndex(
                road.getTo().getName()
            );

            if (ds.union(from, to)) {

                System.out.println(
                    "ACCEPTED: " + road
                );

                totalDistance += road.getDistance();
                acceptedRoads++;

            } else {

                System.out.println(
                    "REJECTED: " + road
                    + " (Would create a cycle)"
                );
            }
        }

        System.out.println("\n===== MST RESULT =====");

        if (acceptedRoads == n - 1) {

            System.out.println(
                "Minimum Total Distance: "
                + totalDistance + " km"
            );

            System.out.println(
                "Selected Roads: " + acceptedRoads
            );

        } else {

            System.out.println(
                "MST cannot be completed. "
                + "The city graph is disconnected."
            );
        }
    }
}
